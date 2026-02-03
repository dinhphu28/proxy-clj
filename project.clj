(defproject proxy-clj "0.1.0-SNAPSHOT"
  :description "Simple Clojure HTTP proxy"
  :url "https://github.com/dinhphu28/proxy-clj"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}

  :dependencies [[org.clojure/clojure "1.12.2"]
                 [ring/ring-core "1.11.0"]
                 [ring/ring-jetty-adapter "1.11.0"]
                 [metosin/reitit-ring "0.7.0"]
                 [http-kit "2.7.0"]
                 ]

  :main ^:skip-aot proxy-clj.core
  :target-path "target/%s"
  :profiles {:uberjar {:aot :all
                       :jvm-opts ["-Dclojure.compiler.direct-linking=true"]}})
