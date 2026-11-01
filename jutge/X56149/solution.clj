(defn punt [x, y] 
  (fn [inst & p] 
    (cond
      (= inst :crt) (list x y)
      (= inst :plr) (list (Math/sqrt (+ (* x x) (* y y))) (* (/ 180.0 Math/PI) (Math/atan2 x y)))
      (= inst :dst) (let [p2 ((first p) :crt), x2 (first p2), y2 (first (rest p2)), dx (- x x2), dy (- y y2)] (Math/sqrt (+ (* dx dx) (* dy dy)))))))

(defn mes-propera [p l]
  ((reduce (fn [pMin pCurrent] (if (< (p :dst pCurrent) (p :dst pMin)) pCurrent pMin)) (first l) l) :crt))