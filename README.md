
# Table of Contents

1.  [What](#orgb35e163)
2.  [Our approach](#org4eef35a)
3.  [How to run](#org88a813d)



<a id="orgb35e163"></a>

# What

This project implements a solution to the problem of finding a partition of a geometric graph (eg. a graph whose vertices are points of \(\mathbb{Z}^2\) and whose edges are represented by the segment between their endpoints) into subgraphs containing no crossing edges. Of course there is always the trivial solution that consists in putting each vertex in a different subgraph, so the goal is to find a partition having a minimal number of classes.

This problem was given at the *Fourth Computational Geometry Challenge*. For more information, visit the website of the [CG:Shop 2022](https://cgshop.ibr.cs.tu-bs.de/competition/cg-shop-2022/#problem-description).


<a id="org4eef35a"></a>

# Our approach

We solved the problem considering only the combinatorics of the instance (eg. what edges crosses), ignoring the geometric aspects. For more information, read our pdf report. Note : the report is note up to date since by the time we have implemented the DSATUR algorithm.

Tuning the algorithm to take the geometry into account would probably be a good idea to improve the quality of the approximations.


<a id="org88a813d"></a>

# How to run

To run the algorithm and compute the solutions, run the main function of the class `algo.Optimize` (to use a greedy coloring algorithm) or `algo.OptimizeDsatur` (to use the DSATUR color algorithm) with a subset of the instances listed in `instances_list.txt` (file at the root of the project) as argument. It might be necessary to increase the maximum heap size in order to run the program for big instances (use `-Xmx8G` as vm argument). Normally, this is only necessary for the DSATUR coloration on the instance `sqrpecn30017`.

