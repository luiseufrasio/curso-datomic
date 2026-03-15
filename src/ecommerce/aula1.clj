(ns ecommerce.aula1
  (:require [clojure.pprint :refer [pprint]]
            [datomic.api :as d]
            [ecommerce.model :as m]
            [ecommerce.db :as db]))

(def conn (db/open-conn))

(db/create-schema conn)

(let [laptop (m/new-product "Laptop" "/laptop" 3500.10M)]
  (d/transact conn [laptop]))

; db para leitura com estado no momento da execução
(def db (d/db conn))

(d/q '[:find  ?entity
       :where [?entity :product/name]] db)

(let [mobile (m/new-product "Mobile Phone" "/mobile-phone" 1500.25M)]
  (d/transact conn [mobile]))

(db/del-db)