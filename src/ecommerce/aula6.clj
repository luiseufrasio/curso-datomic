(ns ecommerce.aula6
  (:require [clojure.pprint :refer [pprint]]
            [datomic.api :as d]
            [ecommerce.model :as m]
            [ecommerce.db :as db]))

(def conn (db/open-conn))

(db/create-schema conn)

(let [laptop (m/new-product "Laptop" "/laptop" 2500.10M)
      mobile (m/new-product "Expensive Mobile" "/mobile" 888888.10M)
      calc { :product/name "Calc with 4 ops"}
      cheap-mobile (m/new-product "Cheap Mobile", "/cheap-mobile", 0.1M)
      ]
  (d/transact conn [laptop, mobile, calc, cheap-mobile]))

(db/all-products-with-min-price (d/db conn) 1)

(db/find-all (d/db conn))

(d/transact conn [[:db/add 17592186045418 :product/keyword "Alienware"]
                  [:db/add 17592186045418 :product/keyword "Intel i7"]])

(d/transact conn [[:db/retract 17592186045418 :product/keyword "Alienware"]])

(d/transact conn [[:db/add 17592186045419 :product/keyword "mobile"]
                  [:db/add 17592186045421 :product/keyword "mobile"]])

(db/all-products-by-keyword (d/db conn) "mobile")
;(db/del-db)