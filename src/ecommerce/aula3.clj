(ns ecommerce.aula3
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

(pprint (db/find-all (d/db conn)))

(pprint (db/find-all-by-slug (d/db conn) "/laptop"))

(pprint (db/all-slugs (d/db conn)))

(pprint (db/all-products-with-prices (d/db conn)))

;;(db/del-db)