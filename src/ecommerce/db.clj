(ns ecommerce.db
  (:require [datomic.api :as d]))

(def db-uri "datomic:dev://localhost:4334/ecommerce")

(defn open-conn []
  (d/create-database db-uri)
  (d/connect db-uri))

(defn del-db []
  (d/delete-database db-uri))

(def schema [{:db/ident       :product/name
              :db/valueType   :db.type/string
              :db/cardinality :db.cardinality/one
              :db/doc         "Product Name"
              }
             {:db/ident       :product/slug
              :db/valueType   :db.type/string
              :db/cardinality :db.cardinality/one
              :db/doc         "product http url"
              }
             {:db/ident       :product/price
              :db/valueType   :db.type/bigdec
              :db/cardinality :db.cardinality/one
              :db/doc         "product price"}
             {:db/ident       :product/keyword
              :db/valueType   :db.type/string
              :db/cardinality :db.cardinality/many}])

(defn create-schema [conn]
  (d/transact conn schema))

(defn find-all [db]
  (d/q '[:find (pull ?entity [*])
         :where [?entity :product/name]] db))

(defn find-all-by-slug [db slug-param]
  (d/q '[:find ?entity
         :in $ ?slug-param
         :where [?entity :product/slug ?slug]]
       db slug-param))

(defn all-slugs [db]
  (d/q '[:find ?value
         :where [_ :product/slug ?value]] db))

(defn all-products-with-prices [db]
  (d/q '[:find ?name, ?price
         :keys product/name, product/price
         :where [?product :product/price ?price]
                [?product :product/name ?name]] db))

(defn all-products-with-min-price [db min-price-param]
  (d/q '[:find ?name, ?price
         :in $, ?min-price
         :keys product/name, product/price
         :where [?product :product/price ?price]
                [?product :product/name ?name]
                [(> ?price ?min-price)]]
       db, min-price-param))

(defn all-products-by-keyword [db keyword-param]
  (d/q '[:find (pull ?p [:product/slug :product/price :product/keyword])
         :in $, ?keyword
         :where [?p :product/keyword ?keyword]]
       db, keyword-param))