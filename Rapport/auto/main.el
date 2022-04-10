(TeX-add-style-hook
 "main"
 (lambda ()
   (setq TeX-command-extra-options
         "-shell-escape")
   (TeX-add-to-alist 'LaTeX-provided-package-options
                     '(("inputenc" "utf8") ("fontenc" "T1") ("geometry" "top=3.5cm" "bottom=3.5cm" "left=2.5cm" "right=2.5cm") ("minted" "cache=false") ("tcolorbox" "breakable")))
   (add-to-list 'LaTeX-verbatim-environments-local "lstlisting")
   (add-to-list 'LaTeX-verbatim-environments-local "minted")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "path")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "url")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "nolinkurl")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "hyperbaseurl")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "hyperimage")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "hyperref")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "href")
   (add-to-list 'LaTeX-verbatim-macros-with-braces-local "lstinline")
   (add-to-list 'LaTeX-verbatim-macros-with-delims-local "path")
   (add-to-list 'LaTeX-verbatim-macros-with-delims-local "lstinline")
   (TeX-run-style-hooks
    "latex2e"
    "article"
    "art10"
    "inputenc"
    "fontenc"
    "amsfonts"
    "amssymb"
    "amsthm"
    "amsmath"
    "amscd"
    "hyperref"
    "enumitem"
    "tikz"
    "tikz-cd"
    "algorithm2e"
    "pgf"
    "graphicx"
    "geometry"
    "textcomp"
    "enumerate"
    "pgfplots"
    "listings"
    "minted"
    "tcolorbox")
   (TeX-add-symbols
    "hdim"
    "PP"
    "R"
    "C"
    "CC"
    "A"
    "N"
    "Z"
    "Q"
    "E"
    "K"
    "F"
    "U"
    "HHH"
    "B"
    "bB"
    "n"
    "g"
    "h"
    "m"
    "z"
    "aA"
    "Prob"
    "eps")
   (LaTeX-add-amsthm-newtheorems
    "Code")
   (LaTeX-add-tcolorbox-tcbuselibraries
    "skins, minted")
   (LaTeX-add-xcolor-definecolors
    "frame"
    "bg"
    "numbg"))
 :latex)

