(ns ecommerce.core
  (:require [clojure.pprint :refer [pprint]]
            [datomic.api :as d]
            [ecommerce.model :as m]
            [ecommerce.db :as db]))
