<h2><a href="https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/E">E. Area of a Circle</a></h2>
<h3>Sheet #1 (Data Types &amp; Conditions) — ICPC Assiut University Community</h3>
<hr>

<p><strong>Time Limit:</strong> 1 second &nbsp;|&nbsp; <strong>Memory Limit:</strong> 256 megabytes</p>

<div><p>Given a number <span class="tex-span"><i>R</i></span> calculate the <span class="tex-font-style-bf">area</span> of a circle using the following formula:</p><p><span class="tex-font-style-bf">Area</span> = <span class="tex-span">π * <i>R</i><sup class="upper-index">2</sup></span>.</p><p><span class="tex-font-style-bf">Note:</span> consider <span class="tex-span">π</span> = <span class="tex-font-style-bf">3.141592653</span>.</p></div>

<h3>Input</h3>
<div class="section-title">Input</div><p>Only one line containing the number <span class="tex-span"><i>R</i></span> (1 <span class="tex-span"> ≤ </span> <span class="tex-span"><i>R</i></span> <span class="tex-span"> ≤ </span> 100).</p>

<h3>Output</h3>
<div class="section-title">Output</div><p>Print the calculated <span class="tex-font-style-bf">area</span>, with <span class="tex-font-style-bf">9</span> digits after the decimal point.</p>

<p><strong class="example">Example 1:</strong></p>

<pre>
<strong>Input:</strong>
2.00
<strong>Output:</strong>
12.566370612
</pre>

<h3>Note</h3>
<div class="section-title">Note</div><p>* Use the data type double for this problem.</p><p>** Use setprecision(9) to print 9 digits after decimal point.</p><p>*** you can use function <span class="tex-font-style-bf">setprecision</span> that are in <span class="tex-font-style-bf">#include&lt;iomanip&gt; </span> library for Example : </p><pre class="lstlisting"><code class="prettyprint nohighlight">#include&lt;iostream&gt;<br>#include&lt;iomanip&gt;<br>using namespace std;<br>int main()<br>{<br>     <img align="middle" class="tex-formula" src="https://espresso.codeforces.com/ebdcc836c4c0ff732bc43827b7b9a72b587b5f5c.png" style="max-width: 100.0%;max-height: 100.0%;">cout &lt;&lt; fixed &lt;&lt; setprecision(9);<br>     <img align="middle" class="tex-formula" src="https://espresso.codeforces.com/ebdcc836c4c0ff732bc43827b7b9a72b587b5f5c.png" style="max-width: 100.0%;max-height: 100.0%;">// your code.<br>}<br></code></pre>
