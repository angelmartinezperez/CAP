(defn aplica [f c]
  (letfn [(g [d] 
             (if (= -1 d) 
               c
               (aplica f (+ (f c) d))))] 
    g))

(defn transforma_a_base_10 
  [b] 
  (aplica #(* b %) 0))