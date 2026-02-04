(ns proxy-clj.core
  (:require
   [ring.adapter.jetty :refer [run-jetty]]
   [proxy-clj.routes :refer [app]])
  (:gen-class))

(defonce server (atom nil))

(defn start []
  (reset! server
          (run-jetty #'app {:port 8080 :join? false}))
  (println "Proxy started on port 8080"))

(defn stop []
  (when @server
    (.stop @server)
    (reset! server nil)
    (println "Proxy stopped")))

(defn -main [& _]
  (start))
