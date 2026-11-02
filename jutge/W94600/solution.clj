(defn until1 [p f v]
  (if (p v) 
    v
    (recur p f (f v))))

; (defn until2 [p f v] (first (filter p (iterate f v))))
(defn until2 [p f v] (->> v (iterate f) (filter p) first))

(defn mcd [a, b] 
  (first (until2
   #(= (first %) (second %)) 
   (partial apply (fn [a, b] (if (> a b) 
                (list (- a b) b)
                (list a (- b a)))))
   (list a b))))