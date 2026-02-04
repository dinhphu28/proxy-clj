(ns proxy-clj.proxy
  (:require
   [org.httpkit.client :as http]))

(def upstream
  (or (System/getenv "UPSTREAM_URL")
      "http://localhost:9000"))

(defn normalize-headers [headers]
  (dissoc headers "host" "content-length"))

(defn stringify-headers [headers]
  (into {}
        (for [[k v] headers]
          [(name k) v])))

(defn clean-response-headers [headers]
  (-> headers
      stringify-headers
      (dissoc "content-length")))

(defn proxy-handler [{:keys [request-method uri query-string headers body]}]
  (let [url (str upstream uri
                 (when query-string
                   (str "?" query-string)))
        resp @(http/request
               {:url url
                :method request-method
                :headers (normalize-headers headers)
                :body body
                :as :stream})]
    {:status  (:status resp)
     :headers (clean-response-headers (:headers resp))
     :body    (:body resp)}))

