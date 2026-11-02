(defn paritat-diferent? [pair] (not (= (even? (first pair)) (even? (second pair)))))
(defn vector-especial? [v] (every? paritat-diferent? (map list v (rest v))))