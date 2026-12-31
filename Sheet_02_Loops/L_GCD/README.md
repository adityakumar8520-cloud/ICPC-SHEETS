<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/L">L. GCD</a></h2>
<h3>Sheet #2 (Loops) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given two numbers <span class="tex-span"><i>A</i></span> and <span class="tex-span"><i>B</i></span>. Print the <span class="tex-font-style-bf">greatest common divisor</span> between <span class="tex-span">(<i>A</i>, <i>B</i>)</span>. </p><p><span class="tex-font-style-bf">Note:</span> The greatest common divisor (<span class="tex-font-style-bf">GCD</span>) of two or more integers, which are not all zeroes, <span class="tex-font-style-bf">is the largest positive integer that divides each of the integers</span>. </p><p><span class="tex-font-style-bf">For example:</span> </p><p>the <span class="tex-font-style-bf">GCD</span> of <span class="tex-font-style-bf">8</span> and <span class="tex-font-style-bf">12</span> is <span class="tex-font-style-bf">4</span>.</p><p>because the numbers that divides both <span class="tex-font-style-bf">8</span> and <span class="tex-font-style-bf">12</span> are <span class="tex-font-style-bf">(1,2,4)</span> and <span class="tex-font-style-bf">4</span> is the largest one .</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line containing two numbers <span class="tex-span"><i>A</i></span> and <span class="tex-span"><i>B</i></span> <span class="tex-span">(1 ≤ <i>A</i>, <i>B</i> ≤ 10<sup class="upper-index">3</sup>)</span>. </p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the <span class="tex-font-style-bf">GCD</span> of <span class="tex-span"><i>A</i></span> and <span class="tex-span"><i>B</i></span>.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
12 8
<strong>Output:</strong>
4
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>What is the greatest common divisor of <span class="tex-font-style-bf">54 and 24</span>?</p><p>*The number 54 can be expressed as a product of two integers in several different ways:</p><p><span class="tex-font-style-bf">54 * 1 = 27 * 2 = 18 * 3 = 9 * 6 ....</span>.</p><p>Thus the <span class="tex-font-style-bf">divisors of 54 </span> are: <span class="tex-font-style-bf">1,2,3,6,9,18,27,54</span></p><p>Similarly, the divisors of 24 are: <span class="tex-font-style-bf">1,2,3,4,6,8,12,24</span></p><p>The numbers that these two lists share in common are <span class="tex-font-style-bf">the common divisors of 54 and 24</span>:</p><p><span class="tex-font-style-bf"> 1,2,3,6 </span></p><p>The greatest of these is 6. That is, the greatest common divisor of 54 and 24. One writes:</p><p><span class="tex-font-style-bf">gcd(54,24) = 6</span>.</p>
