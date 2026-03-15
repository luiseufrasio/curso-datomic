(ns ecommerce.aula2
  (:require [clojure.pprint :refer [pprint]]
            [datomic.api :as d]
            [ecommerce.model :as m]
            [ecommerce.db :as db]))

(def conn (db/open-conn))

(db/create-schema conn)

(let [calc { :product/name "Calc with 4 ops"}]
  (d/transact conn [calc]))

;; did not work, for empty is just do not add
(let [radio-clock { :product/name "Radio with clock" :product/slug nil}]
  (d/transact conn [radio-clock]))

(let [cheap-mobile (m/new-product "Cheap Mobile Phone" "/cheap-mobile-phone" 500.25M)
      result @(d/transact conn [cheap-mobile])]
  (pprint (-> result :tempids vals first))
  )

(pprint @(d/transact conn [[:db/add 17592186045426 :product/price 900.00M]]))

(pprint @(d/transact conn [[:db/retract 17592186045426 :product/slug "/cheap-mobile-phone"]]))

(db/del-db)