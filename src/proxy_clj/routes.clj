(ns proxy-clj.routes
  (:require
   [reitit.ring :as ring]
   [proxy-clj.proxy :refer [proxy-handler]]))

(def app
  (ring/ring-handler
   (ring/router
    [["/*path" {:handler proxy-handler}]])))
