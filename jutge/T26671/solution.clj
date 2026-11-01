(defn digit2int [d]
  (cond
    (nil? d) nil
    (= d \I) 1
    (= d \V) 5
    (= d \X) 10
    (= d \L) 50
    (= d \C) 100
    (= d \D) 500
    (= d \M) 1000))

(defn roman2int [s] 
  (letfn [(roman2int_interior [s c]
          (let [d1 (digit2int (first s)), d2 (digit2int (first (rest s)))] 
            (cond 
              (empty? s) c
              (nil? d2) (+ c d1)
              (< d1 d2) (roman2int_interior (rest s) (- c d1))
              :else (roman2int_interior (rest s) (+ c d1))
              )))] (roman2int_interior s 0)))

(defn roman2int2 [s] 
  (loop [s s c 0] 
    (let [d1 (digit2int (first s)), d2 (digit2int (first (rest s)))]
              (cond
                (empty? s) c
                (nil? d2) (+ c d1)
                (< d1 d2) (recur (rest s) (- c d1))
                :else (recur (rest s) (+ c d1))))))