(ns ecommerce.aula5
  (:require [clojure.pprint :refer [pprint]]
            [datomic.api :as d]
            [ecommerce.model :as m]
            [ecommerce.db :as db]))

(def conn (db/open-conn))

(db/create-schema conn)

(let [laptop (m/new-product "Laptop" "/laptop" 2500.10M)
      mobile (m/new-product "Expensive Mobile" "/mobile" 888888.10M)
      result @(d/transact conn [laptop, mobile])]
  (pprint result))

(def past-snapshot (d/db conn))

(let [calc { :product/name "Calc with 4 ops"}
      cheap-mobile (m/new-product "Cheap Mobile", "/cheap-mobile", 0.1M)
      result @(d/transact conn [calc, cheap-mobile])]
  (pprint result))

(pprint (count (db/find-all (d/db conn))))

; running with past data
(pprint (db/find-all past-snapshot))

(pprint (count (db/find-all (d/as-of (d/db conn) #inst "2026-03-15T18:40:50.283-00:00"))))

;(db/del-db)