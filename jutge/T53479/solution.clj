;; (defn creixent [s]
;;   (letfn [(auxiliar [sp]
;;             (if (empty? sp)
;;               true
;;               (and (< (first (first sp)) (second (first sp)))
;;                    (auxiliar (rest sp)))))]
;;     (let [ss (map list s (rest s))]
;;       (auxiliar ss))))

(defn foldr
  [f val coll]
  (if (empty? coll) val
      (f (first coll) (foldr f val (rest coll)))))

(def fold foldr)

(defn creixent [s]
  (let [ss (map list s (rest s))]
    (fold #(and %2 (< (first %1) (second %1))) true ss)))