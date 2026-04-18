package com.JavaProj01.engine;

import java.util.*;


public class PatternEngine {

    public Map<String,Object> analyze(String input){
        Map<String,Object> result;

        // ── GROUP K: Name Detection (checked BEFORE numeric parsing) ──
        result = checkName(input);
        if(result != null) return result;

        List<Integer> seq = parseInput(input);

        // ── GROUP A: Basic Progressions ──────────────────────────────
        result = checkConstant(seq);
        if(result != null) return result;

        result = checkFibonacci(seq);
        if(result != null) return result;

        result = checkArithmetic(seq);
        if(result != null) return result;

        result = checkGeometric(seq);
        if(result != null) return result;

        // ── GROUP B: Power & Root Numbers ────────────────────────────
        result = checkSquare(seq);
        if(result != null) return result;

        result = checkCube(seq);
        if(result != null) return result;

        result = checkPowerOfTwo(seq);
        if(result != null) return result;

        result = checkPowerOfThree(seq);
        if(result != null) return result;

        result = checkPowerOfN(seq);
        if(result != null) return result;

        // ── GROUP C: Number Theory ────────────────────────────────────
        result = checkPrime(seq);
        if(result != null) return result;

        result = checkTriangular(seq);
        if(result != null) return result;

        result = checkFactorial(seq);
        if(result != null) return result;

        result = checkPentagonal(seq);
        if(result != null) return result;

        result = checkHexagonal(seq);
        if(result != null) return result;

        result = checkCatalan(seq);
        if(result != null) return result;

        result = checkPerfect(seq);
        if(result != null) return result;

        result = checkPrimePowers(seq);
        if(result != null) return result;

        // ── GROUP D: Difference-Based ─────────────────────────────────
        result = checkQuadratic(seq);
        if(result != null) return result;

        result = checkCubicPolynomial(seq);
        if(result != null) return result;

        // ── GROUP E: Ratio & Sign Patterns ───────────────────────────
        result = checkOscillatingGP(seq);
        if(result != null) return result;

        result = checkHarmonic(seq);
        if(result != null) return result;

        result = checkArithmeticGeometricBlend(seq);
        if(result != null) return result;

        // ── GROUP F: Structural Patterns ─────────────────────────────
        result = checkAlternating(seq);
        if(result != null) return result;

        result = checkRepeatingCycle(seq);
        if(result != null) return result;

        result = checkInterleavedAP(seq);
        if(result != null) return result;

        result = checkRunLengthEncoded(seq);
        if(result != null) return result;

        // ── GROUP G: Additive Variants ────────────────────────────────
        result = checkLucas(seq);
        if(result != null) return result;

        result = checkTribonacci(seq);
        if(result != null) return result;

        result = checkPell(seq);
        if(result != null) return result;

        result = checkPadovan(seq);
        if(result != null) return result;

        // ── GROUP H: Composite Patterns ───────────────────────────────
        result = checkSumOfSquares(seq);
        if(result != null) return result;

        result = checkSumOfCubes(seq);
        if(result != null) return result;

        result = checkDoubleAP(seq);
        if(result != null) return result;

        result = checkAbsoluteDifference(seq);
        if(result != null) return result;

        result = checkNthMultipleOfPrimes(seq);
        if(result != null) return result;

        // ── GROUP I: Special Sequences ────────────────────────────────
        result = checkDigitSum(seq);
        if(result != null) return result;

        result = checkSelfDescribing(seq);
        if(result != null) return result;

        // ── GROUP J: Modular / Remainder ──────────────────────────────
        result = checkModCycle(seq);
        if(result != null) return result;

        result = checkPowersModN(seq);
        if(result != null) return result;

        return unknownPattern();
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP K — NAME DETECTION
    // ─────────────────────────────────────────────────────────────────

    // #40 — Name Greeting  e.g. "Anshu" → "Hello Anshu Welcome, Give me a Pattern to Help you"
    private Map<String,Object> checkName(String raw){
        if(raw == null) return null;
        String trimmed = raw.trim();
        // A name: only letters and spaces, starts with a letter, max 50 chars
        if(!trimmed.matches("[A-Za-z][A-Za-z\\s]{0,48}")) return null;
        String name = capitalizeName(trimmed);
        Map<String,Object> r = new LinkedHashMap<>();
        r.put("pattern",    "Name Detected");
        r.put("message",    "Hello " + name + " Welcome, Give me a Pattern to Help you");
        r.put("name",       name);
        r.put("nextValues", new java.util.ArrayList<>());
        r.put("confidence", "100%");
        return r;
    }

    private String capitalizeName(String s){
        String[] words = s.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(String w : words){
            if(sb.length() > 0) sb.append(" ");
            sb.append(Character.toUpperCase(w.charAt(0)));
            sb.append(w.substring(1).toLowerCase());
        }
        return sb.toString();
    }

    // ─────────────────────────────────────────────────────────────────
    //  HELPERS
    // ─────────────────────────────────────────────────────────────────

    private List<Integer> parseInput(String input){
        String[] nums = input.split(",");
        List<Integer> seq = new ArrayList<>();
        for(String n : nums) seq.add(Integer.parseInt(n.trim()));
        return seq;
    }

    private Map<String,Object> build(String pattern, String confidence,
                                      String extraKey, Object extraVal,
                                      List<Integer> next){
        Map<String,Object> r = new LinkedHashMap<>();
        r.put("pattern", pattern);
        if(extraKey != null) r.put(extraKey, extraVal);
        r.put("nextValues", next);
        r.put("confidence", confidence);
        return r;
    }

    private boolean isPrime(int n){
        if(n <= 1) return false;
        for(int i=2; i<=(int)Math.sqrt(n); i++) if(n%i==0) return false;
        return true;
    }

    private long factorial(int n){
        long f=1; for(int i=2;i<=n;i++) f*=i; return f;
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP A — BASIC PROGRESSIONS
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #1 — Constant  e.g. 5,5,5,5
    private Map<String,Object> checkConstant(List<Integer> seq){
        if(seq.size() < 2) return null;
        int v = seq.get(0);
        for(int x : seq) if(x != v) return null;
        List<Integer> next = Arrays.asList(v,v,v);
        return build("Constant Sequence","99%","value",v,next);
    }

    // EXISTING #2 — Fibonacci  e.g. 1,1,2,3,5
    private Map<String,Object> checkFibonacci(List<Integer> seq){
        if(seq.size()<3) return null;
        for(int i=2;i<seq.size();i++)
            if(!seq.get(i).equals(seq.get(i-1)+seq.get(i-2))) return null;
        List<Integer> next=new ArrayList<>();
        int a=seq.get(seq.size()-2), b=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){int c=a+b;next.add(c);a=b;b=c;}
        return build("Fibonacci Sequence","99%",null,null,next);
    }

    // EXISTING #3 — Arithmetic  e.g. 2,4,6,8
    private Map<String,Object> checkArithmetic(List<Integer> seq){
        if(seq.size()<2) return null;
        int d=seq.get(1)-seq.get(0);
        for(int i=1;i<seq.size()-1;i++)
            if(seq.get(i+1)-seq.get(i)!=d) return null;
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last+=d;next.add(last);}
        return build("Arithmetic Progression","97%","commonDifference",d,next);
    }

    // EXISTING #4 — Geometric  e.g. 3,6,12,24
    private Map<String,Object> checkGeometric(List<Integer> seq){
        if(seq.size()<2||seq.get(0)==0) return null;
        double ratio=(double)seq.get(1)/seq.get(0);
        if(ratio<=0) return null;
        for(int i=1;i<seq.size()-1;i++){
            if(seq.get(i)==0) return null;
            if(Math.abs((double)seq.get(i+1)/seq.get(i)-ratio)>0.001) return null;
        }
        List<Integer> next=new ArrayList<>();
        double last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last*=ratio;next.add((int)last);}
        return build("Geometric Progression","98%","commonRatio",ratio,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP B — POWER & ROOT NUMBERS
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #5 — Square Numbers  e.g. 1,4,9,16
    private Map<String,Object> checkSquare(List<Integer> seq){
        for(int n:seq){int r=(int)Math.sqrt(n);if(r*r!=n)return null;}
        List<Integer> next=new ArrayList<>();
        int lr=(int)Math.sqrt(seq.get(seq.size()-1));
        for(int i=1;i<=3;i++) next.add((lr+i)*(lr+i));
        return build("Square Numbers","96%",null,null,next);
    }

    // EXISTING #6 — Cube Numbers  e.g. 1,8,27,64
    private Map<String,Object> checkCube(List<Integer> seq){
        for(int n:seq){int r=(int)Math.round(Math.cbrt(n));if(r*r*r!=n)return null;}
        List<Integer> next=new ArrayList<>();
        int lr=(int)Math.round(Math.cbrt(seq.get(seq.size()-1)));
        for(int i=1;i<=3;i++){int v=lr+i;next.add(v*v*v);}
        return build("Cube Numbers","96%",null,null,next);
    }

    // NEW #7 — Powers of 2  e.g. 1,2,4,8,16
    private Map<String,Object> checkPowerOfTwo(List<Integer> seq){
        for(int n:seq){
            if(n<=0||(n&(n-1))!=0) return null; // not a power of 2
        }
        // verify consecutive: each term = 2 * previous
        for(int i=1;i<seq.size();i++)
            if(seq.get(i)!=seq.get(i-1)*2) return null;
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last*=2;next.add(last);}
        return build("Powers of 2","99%",null,null,next);
    }

    // NEW #8 — Powers of 3  e.g. 1,3,9,27,81
    private Map<String,Object> checkPowerOfThree(List<Integer> seq){
        for(int i=1;i<seq.size();i++)
            if(seq.get(i)!=seq.get(i-1)*3) return null;
        // verify first element is a power of 3
        int n=seq.get(0); if(n<=0) return null;
        while(n%3==0) n/=3;
        if(n!=1) return null;
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last*=3;next.add(last);}
        return build("Powers of 3","99%",null,null,next);
    }

    // NEW #9 — Power of N (general, base detected)  e.g. 5,25,125,625
    private Map<String,Object> checkPowerOfN(List<Integer> seq){
        if(seq.size()<3||seq.get(0)<=0) return null;
        // check if ratio is constant integer
        if(seq.get(0)==0) return null;
        int base=seq.get(1)/seq.get(0);
        if(base<2||seq.get(1)%seq.get(0)!=0) return null;
        for(int i=1;i<seq.size();i++)
            if(seq.get(i-1)==0||seq.get(i)!=seq.get(i-1)*base) return null;
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last*=base;next.add(last);}
        return build("Powers of "+base,"98%","base",base,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP C — NUMBER THEORY
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #10 — Prime Numbers  e.g. 2,3,5,7,11
    private Map<String,Object> checkPrime(List<Integer> seq){
        for(int n:seq) if(!isPrime(n)) return null;
        List<Integer> next=new ArrayList<>();
        int num=seq.get(seq.size()-1)+1;
        while(next.size()<3){if(isPrime(num))next.add(num);num++;}
        return build("Prime Numbers","95%",null,null,next);
    }

    // EXISTING #11 — Triangular Numbers  e.g. 1,3,6,10,15
    private Map<String,Object> checkTriangular(List<Integer> seq){
        int n=1;
        for(int val:seq){if(val!=n*(n+1)/2)return null;n++;}
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){next.add(n*(n+1)/2);n++;}
        return build("Triangular Numbers","95%",null,null,next);
    }

    // EXISTING #12 — Factorial  e.g. 1,1,2,6,24,120
    private Map<String,Object> checkFactorial(List<Integer> seq){
        int fact=1,n=1;
        for(int val:seq){fact*=n;if(val!=fact)return null;n++;}
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){fact*=n;next.add(fact);n++;}
        return build("Factorial Numbers","97%",null,null,next);
    }

    // NEW #13 — Pentagonal Numbers  e.g. 1,5,12,22,35
    // Formula: P(n) = n(3n-1)/2
    private Map<String,Object> checkPentagonal(List<Integer> seq){
        int n=1;
        for(int val:seq){if(val!=n*(3*n-1)/2)return null;n++;}
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){next.add(n*(3*n-1)/2);n++;}
        return build("Pentagonal Numbers","95%",null,null,next);
    }

    // NEW #14 — Hexagonal Numbers  e.g. 1,6,15,28,45
    // Formula: H(n) = n(2n-1)
    private Map<String,Object> checkHexagonal(List<Integer> seq){
        int n=1;
        for(int val:seq){if(val!=n*(2*n-1))return null;n++;}
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){next.add(n*(2*n-1));n++;}
        return build("Hexagonal Numbers","95%",null,null,next);
    }

    // NEW #15 — Catalan Numbers  e.g. 1,1,2,5,14,42
    // C(n) = (2n)! / ((n+1)! * n!)
    private Map<String,Object> checkCatalan(List<Integer> seq){
        if(seq.size()<4) return null;
        List<Long> cats=new ArrayList<>();
        for(int i=0;i<seq.size()+3;i++){
            long c=factorial(2*i)/(factorial(i+1)*factorial(i));
            cats.add(c);
        }
        for(int i=0;i<seq.size();i++)
            if(seq.get(i)!=cats.get(i).intValue()) return null;
        List<Integer> next=new ArrayList<>();
        for(int i=seq.size();i<seq.size()+3;i++) next.add(cats.get(i).intValue());
        return build("Catalan Numbers","96%",null,null,next);
    }

    // NEW #16 — Perfect Numbers  e.g. 6,28,496,8128
    private Map<String,Object> checkPerfect(List<Integer> seq){
        if(seq.size()<2) return null;
        int[] known={6,28,496,8128,33550336};
        for(int val:seq){
            boolean found=false;
            for(int p:known) if(p==val){found=true;break;}
            if(!found) return null;
        }
        // verify ordering
        List<Integer> knownList=new ArrayList<>();
        for(int p:known) knownList.add(p);
        int idx=knownList.indexOf(seq.get(seq.size()-1));
        if(idx<0) return null;
        List<Integer> next=new ArrayList<>();
        for(int i=idx+1;i<knownList.size()&&next.size()<3;i++) next.add(knownList.get(i));
        while(next.size()<3) next.add(-1); // beyond known range
        return build("Perfect Numbers","90%",null,null,next);
    }

    // NEW #17 — Squares of Primes  e.g. 4,9,25,49,121
    private Map<String,Object> checkPrimePowers(List<Integer> seq){
        for(int n:seq){
            int root=(int)Math.round(Math.sqrt(n));
            if(root*root!=n||!isPrime(root)) return null;
        }
        List<Integer> next=new ArrayList<>();
        int lastPrime=(int)Math.round(Math.sqrt(seq.get(seq.size()-1)));
        int candidate=lastPrime+1;
        while(next.size()<3){
            if(isPrime(candidate)) next.add(candidate*candidate);
            candidate++;
        }
        return build("Squares of Prime Numbers","95%",null,null,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP D — DIFFERENCE-BASED
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #18 — Quadratic (2nd order AP)  e.g. 2,5,10,17,26
    private Map<String,Object> checkQuadratic(List<Integer> seq){
        if(seq.size()<4) return null;
        List<Integer> d1=new ArrayList<>();
        for(int i=1;i<seq.size();i++) d1.add(seq.get(i)-seq.get(i-1));
        int d2=d1.get(1)-d1.get(0);
        if(d2==0) return null;
        for(int i=1;i<d1.size()-1;i++) if(d1.get(i+1)-d1.get(i)!=d2) return null;
        List<Integer> next=new ArrayList<>();
        int lastD=d1.get(d1.size()-1),last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){lastD+=d2;last+=lastD;next.add(last);}
        return build("Quadratic Sequence","94%","secondDifference",d2,next);
    }

    // NEW #19 — Cubic Polynomial (3rd order AP)  e.g. 1,6,15,28,45,66
    private Map<String,Object> checkCubicPolynomial(List<Integer> seq){
        if(seq.size()<5) return null;
        // compute differences up to 3rd order
        List<Integer> d=new ArrayList<>(seq);
        for(int order=1;order<=3;order++){
            List<Integer> nd=new ArrayList<>();
            for(int i=1;i<d.size();i++) nd.add(d.get(i)-d.get(i-1));
            d=nd;
        }
        // 3rd differences must be constant non-zero
        int d3=d.get(0); if(d3==0) return null;
        for(int v:d) if(v!=d3) return null;

        // rebuild to predict
        List<Integer> level0=new ArrayList<>(seq);
        List<Integer> level1=new ArrayList<>();
        for(int i=1;i<seq.size();i++) level1.add(seq.get(i)-seq.get(i-1));
        List<Integer> level2=new ArrayList<>();
        for(int i=1;i<level1.size();i++) level2.add(level1.get(i)-level1.get(i-1));

        List<Integer> next=new ArrayList<>();
        int l2=level2.get(level2.size()-1);
        int l1=level1.get(level1.size()-1);
        int l0=level0.get(level0.size()-1);
        for(int i=0;i<3;i++){
            l2+=d3; l1+=l2; l0+=l1;
            next.add(l0);
        }
        return build("Cubic Polynomial Sequence","93%","thirdDifference",d3,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP E — RATIO & SIGN PATTERNS
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #20 — Oscillating GP (alternating sign)  e.g. 2,-4,8,-16
    private Map<String,Object> checkOscillatingGP(List<Integer> seq){
        if(seq.size()<3||seq.get(0)==0) return null;
        double ratio=(double)seq.get(1)/seq.get(0);
        if(ratio>=0) return null;
        for(int i=1;i<seq.size()-1;i++){
            if(seq.get(i)==0) return null;
            if(Math.abs((double)seq.get(i+1)/seq.get(i)-ratio)>0.001) return null;
        }
        List<Integer> next=new ArrayList<>();
        double last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last*=ratio;next.add((int)last);}
        return build("Oscillating Geometric (Alternating Sign)","95%","commonRatio",ratio,next);
    }

    // NEW #21 — Harmonic-like integer sequence  e.g. 120,60,40,30,24
    // Detects when terms = K/n for integer K and n=1,2,3...
    private Map<String,Object> checkHarmonic(List<Integer> seq){
        if(seq.size()<4) return null;
        // K = seq[0] * 1, seq[1] * 2, etc.
        int K=seq.get(0);
        for(int i=0;i<seq.size();i++){
            if(K%(i+1)!=0) return null;         // K must be divisible
            if(K/(i+1)!=seq.get(i)) return null; // must match
        }
        List<Integer> next=new ArrayList<>();
        for(int i=1;i<=3;i++){
            int denom=seq.size()+i;
            if(K%denom!=0) return null;
            next.add(K/denom);
        }
        return build("Harmonic Sequence (K/n)","93%","K",K,next);
    }

    // NEW #22 — Arithmetic-Geometric Blend  e.g. 1,4,9,28,65  (a_n = n^2 * 2^(n-1) style)
    // Simpler version: a_n = (a + (n-1)*d) * r^(n-1)
    private Map<String,Object> checkArithmeticGeometricBlend(List<Integer> seq){
        if(seq.size()<4) return null;
        // ratio of ratios of ratios should converge — use heuristic:
        // check if seq[i] / seq[i-1] is steadily increasing by a fixed gap
        if(seq.get(0)==0||seq.get(1)==0) return null;
        double r1=(double)seq.get(1)/seq.get(0);
        double r2=(double)seq.get(2)/seq.get(1);
        double dr=r2-r1;
        if(Math.abs(dr)<0.1) return null; // ratios not growing → plain GP
        for(int i=2;i<seq.size()-1;i++){
            double r=(double)seq.get(i+1)/seq.get(i);
            double expected=r1+(i)*dr;
            if(Math.abs(r-expected)>0.5) return null;
        }
        List<Integer> next=new ArrayList<>();
        double last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){
            double rNext=r1+(seq.size()-1+i)*dr;
            last*=rNext;
            next.add((int)Math.round(last));
        }
        return build("Arithmetic-Geometric Blend","85%",null,null,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP F — STRUCTURAL PATTERNS
    // ─────────────────────────────────────────────────────────────────

    // EXISTING #23 — Alternating Two Values  e.g. 3,7,3,7,3
    private Map<String,Object> checkAlternating(List<Integer> seq){
        if(seq.size()<4) return null;
        int a=seq.get(0),b=seq.get(1);
        if(a==b) return null;
        for(int i=0;i<seq.size();i++){
            int exp=(i%2==0)?a:b;
            if(!seq.get(i).equals(exp)) return null;
        }
        List<Integer> next=new ArrayList<>();
        int li=seq.size()-1;
        for(int i=1;i<=3;i++) next.add(((li+i)%2==0)?a:b);
        return build("Alternating Sequence ("+a+" <-> "+b+")","96%",
                "values",Arrays.asList(a,b),next);
    }

    // EXISTING #24 — Repeating Cycle  e.g. 1,2,3,1,2,3
    private Map<String,Object> checkRepeatingCycle(List<Integer> seq){
        if(seq.size()<6) return null;
        for(int cl=2;cl<=seq.size()/2;cl++){
            boolean ok=true;
            for(int i=cl;i<seq.size();i++)
                if(!seq.get(i).equals(seq.get(i%cl))){ok=false;break;}
            if(ok){
                List<Integer> cycle=new ArrayList<>(seq.subList(0,cl));
                List<Integer> next=new ArrayList<>();
                int li=seq.size()-1;
                for(int i=1;i<=3;i++) next.add(seq.get((li+i)%cl));
                return build("Repeating Cycle (length "+cl+")","93%","cycle",cycle,next);
            }
        }
        return null;
    }

    // NEW #25 — Interleaved Two APs  e.g. 1,10,3,20,5,30  (odd positions: 1,3,5 / even: 10,20,30)
    private Map<String,Object> checkInterleavedAP(List<Integer> seq){
        if(seq.size()<6) return null;
        List<Integer> odd=new ArrayList<>(),even=new ArrayList<>();
        for(int i=0;i<seq.size();i++) (i%2==0?odd:even).add(seq.get(i));
        if(odd.size()<2||even.size()<2) return null;
        int d1=odd.get(1)-odd.get(0),d2=even.get(1)-even.get(0);
        for(int i=1;i<odd.size()-1;i++) if(odd.get(i+1)-odd.get(i)!=d1) return null;
        for(int i=1;i<even.size()-1;i++) if(even.get(i+1)-even.get(i)!=d2) return null;
        // predict next 3 alternating
        List<Integer> next=new ArrayList<>();
        int lo=odd.get(odd.size()-1),le=even.get(even.size()-1);
        boolean nextIsOdd=(seq.size()%2==0); // after last element
        for(int i=0;i<3;i++){
            if(nextIsOdd){lo+=d1;next.add(lo);}
            else{le+=d2;next.add(le);}
            nextIsOdd=!nextIsOdd;
        }
        return build("Interleaved Two APs","91%",
                "differences",Arrays.asList(d1,d2),next);
    }

    // NEW #26 — Run-Length Encoded  e.g. 1,2,2,3,3,3,4,4,4,4
    // n appears exactly n times
    private Map<String,Object> checkRunLengthEncoded(List<Integer> seq){
        if(seq.size()<3) return null;
        int idx=0,n=1;
        while(idx<seq.size()){
            for(int k=0;k<n;k++){
                if(idx>=seq.size()||seq.get(idx)!=n) return null;
                idx++;
            }
            n++;
        }
        // predict: next number is n, appears n times
        List<Integer> next=new ArrayList<>();
        for(int k=0;k<Math.min(3,n);k++) next.add(n);
        return build("Run-Length Encoded (n appears n times)","94%","nextRun",n,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP G — ADDITIVE VARIANTS
    // ─────────────────────────────────────────────────────────────────

    // NEW #27 — Lucas Numbers  e.g. 2,1,3,4,7,11,18
    private Map<String,Object> checkLucas(List<Integer> seq){
        if(seq.size()<4) return null;
        if(seq.get(0)!=2||seq.get(1)!=1) return null;
        for(int i=2;i<seq.size();i++)
            if(!seq.get(i).equals(seq.get(i-1)+seq.get(i-2))) return null;
        List<Integer> next=new ArrayList<>();
        int a=seq.get(seq.size()-2),b=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){int c=a+b;next.add(c);a=b;b=c;}
        return build("Lucas Numbers","98%",null,null,next);
    }

    // NEW #28 — Tribonacci  e.g. 0,0,1,1,2,4,7,13
    private Map<String,Object> checkTribonacci(List<Integer> seq){
        if(seq.size()<5) return null;
        for(int i=3;i<seq.size();i++)
            if(!seq.get(i).equals(seq.get(i-1)+seq.get(i-2)+seq.get(i-3))) return null;
        List<Integer> next=new ArrayList<>();
        int sz=seq.size();
        int a=seq.get(sz-3),b=seq.get(sz-2),c=seq.get(sz-1);
        for(int i=0;i<3;i++){int d=a+b+c;next.add(d);a=b;b=c;c=d;}
        return build("Tribonacci Sequence","97%",null,null,next);
    }

    // NEW #29 — Pell Numbers  e.g. 0,1,2,5,12,29,70
    // P(n) = 2*P(n-1) + P(n-2)
    private Map<String,Object> checkPell(List<Integer> seq){
        if(seq.size()<4) return null;
        if(seq.get(0)!=0||seq.get(1)!=1) return null;
        for(int i=2;i<seq.size();i++)
            if(!seq.get(i).equals(2*seq.get(i-1)+seq.get(i-2))) return null;
        List<Integer> next=new ArrayList<>();
        int a=seq.get(seq.size()-2),b=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){int c=2*b+a;next.add(c);a=b;b=c;}
        return build("Pell Numbers","98%",null,null,next);
    }

    // NEW #30 — Padovan Sequence  e.g. 1,1,1,2,2,3,4,5,7,9
    // P(n) = P(n-2) + P(n-3)
    private Map<String,Object> checkPadovan(List<Integer> seq){
        if(seq.size()<5) return null;
        if(seq.get(0)!=1||seq.get(1)!=1||seq.get(2)!=1) return null;
        for(int i=3;i<seq.size();i++)
            if(!seq.get(i).equals(seq.get(i-2)+seq.get(i-3))) return null;
        List<Integer> next=new ArrayList<>();
        int sz=seq.size();
        int a=seq.get(sz-3),b=seq.get(sz-2),c=seq.get(sz-1);
        for(int i=0;i<3;i++){int d=b+a;next.add(d);a=b;b=c;c=d;}
        return build("Padovan Sequence","97%",null,null,next);
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP H — COMPOSITE PATTERNS
    // ─────────────────────────────────────────────────────────────────

    // NEW #31 — Sum of First N Squares  e.g. 1,5,14,30,55
    // S(n) = n(n+1)(2n+1)/6
    private Map<String,Object> checkSumOfSquares(List<Integer> seq){
        int n=1;
        for(int val:seq){if(val!=n*(n+1)*(2*n+1)/6)return null;n++;}
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){next.add(n*(n+1)*(2*n+1)/6);n++;}
        return build("Sum of First N Squares","96%",null,null,next);
    }

    // NEW #32 — Sum of First N Cubes  e.g. 1,9,36,100,225
    // S(n) = [n(n+1)/2]^2
    private Map<String,Object> checkSumOfCubes(List<Integer> seq){
        int n=1;
        for(int val:seq){
            int s=n*(n+1)/2;
            if(val!=s*s) return null;
            n++;
        }
        List<Integer> next=new ArrayList<>();
        for(int i=0;i<3;i++){int s=n*(n+1)/2;next.add(s*s);n++;}
        return build("Sum of First N Cubes","96%",null,null,next);
    }

    // NEW #33 — Double AP (each term = 2 * previous term + constant)
    // e.g. 3,7,15,31,63  → a(n) = 2*a(n-1) + 1
    private Map<String,Object> checkDoubleAP(List<Integer> seq){
        if(seq.size()<3) return null;
        int c=seq.get(1)-2*seq.get(0);
        for(int i=1;i<seq.size();i++)
            if(seq.get(i)!=2*seq.get(i-1)+c) return null;
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        for(int i=0;i<3;i++){last=2*last+c;next.add(last);}
        return build("Double AP (a_n = 2*a_n-1 + "+c+")","95%","constant",c,next);
    }

    // NEW #34 — Absolute Difference from Previous  e.g. 10,6,2,4,0,4,8...
    // Where differences alternate sign but constant magnitude
    private Map<String,Object> checkAbsoluteDifference(List<Integer> seq){
        if(seq.size()<5) return null;
        int absDiff=Math.abs(seq.get(1)-seq.get(0));
        if(absDiff==0) return null;
        for(int i=1;i<seq.size();i++)
            if(Math.abs(seq.get(i)-seq.get(i-1))!=absDiff) return null;
        // must NOT be plain AP (signs must vary)
        int d=seq.get(1)-seq.get(0);
        boolean isPlainAP=true;
        for(int i=1;i<seq.size();i++)
            if(seq.get(i)-seq.get(i-1)!=d){isPlainAP=false;break;}
        if(isPlainAP) return null;
        // predict
        List<Integer> next=new ArrayList<>();
        int last=seq.get(seq.size()-1);
        int lastDiff=seq.get(seq.size()-1)-seq.get(seq.size()-2);
        for(int i=0;i<3;i++){
            lastDiff=-lastDiff; // flip sign
            last+=lastDiff;
            next.add(last);
        }
        return build("Zigzag (constant absolute difference "+absDiff+")","90%",
                "absDifference",absDiff,next);
    }

    // NEW #35 — N-th Multiples of Primes  e.g. 6,10,14,22,26 (2*primes)
    private Map<String,Object> checkNthMultipleOfPrimes(List<Integer> seq){
        if(seq.size()<3) return null;
        for(int mult=2;mult<=5;mult++){
            boolean ok=true;
            List<Integer> primes=new ArrayList<>();
            int p=2;
            while(primes.size()<seq.size()+3){
                if(isPrime(p)) primes.add(p);
                p++;
            }
            for(int i=0;i<seq.size();i++)
                if(seq.get(i)!=mult*primes.get(i)){ok=false;break;}
            if(ok){
                List<Integer> next=new ArrayList<>();
                for(int i=seq.size();i<seq.size()+3;i++) next.add(mult*primes.get(i));
                return build(mult+"× Prime Numbers","94%","multiplier",mult,next);
            }
        }
        return null;
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP I — SPECIAL SEQUENCES
    // ─────────────────────────────────────────────────────────────────

    // NEW #36 — Digit Sum Sequence  e.g. 1,2,3,4,5,6,7,8,9,1,2...
    // (digit sum of n, for n = 1, 2, 3...)
    private Map<String,Object> checkDigitSum(List<Integer> seq){
        if(seq.size()<6) return null;
        for(int i=0;i<seq.size();i++){
            if(seq.get(i)!=digitSum(i+1)) return null;
        }
        List<Integer> next=new ArrayList<>();
        for(int i=seq.size();i<seq.size()+3;i++) next.add(digitSum(i+1));
        return build("Digit Sum Sequence","94%",null,null,next);
    }

    private int digitSum(int n){
        int s=0; while(n>0){s+=n%10;n/=10;} return s;
    }

    // NEW #37 — Kolakoski-like Self-Describing  e.g. 1,2,2,1,1,2,1,2,2,1
    // Each term describes the run-length of the sequence itself
    // Only validates known prefix; predicts next 3
    private Map<String,Object> checkSelfDescribing(List<Integer> seq){
        if(seq.size()<8) return null;
        // Pre-generated Kolakoski sequence (1s and 2s)
        int[] kolakoski=generateKolakoski(seq.size()+3);
        for(int i=0;i<seq.size();i++)
            if(seq.get(i)!=kolakoski[i]) return null;
        List<Integer> next=new ArrayList<>();
        for(int i=seq.size();i<seq.size()+3;i++) next.add(kolakoski[i]);
        return build("Kolakoski Self-Describing Sequence","91%",null,null,next);
    }

    private int[] generateKolakoski(int length){
        int[] seq=new int[length+50];
        seq[0]=1;seq[1]=2;seq[2]=2;
        int idx=1,val=1,count=0;
        for(int i=3;i<length+50;){
            int runs=seq[idx];
            for(int j=0;j<runs&&i<length+50;j++) seq[i++]=(val==1)?2:1;
            val=(val==1)?2:1;
            idx++;
        }
        int[] result=new int[length];
        System.arraycopy(seq,0,result,0,length);
        return result;
    }

    // ─────────────────────────────────────────────────────────────────
    //  GROUP J — MODULAR / REMAINDER
    // ─────────────────────────────────────────────────────────────────

    // NEW #38 — Mod-K Cycle  e.g. n mod 5: 1,2,3,4,0,1,2,3,4,0
    private Map<String,Object> checkModCycle(List<Integer> seq){
        if(seq.size()<6) return null;
        for(int k=2;k<=10;k++){
            boolean ok=true;
            for(int i=0;i<seq.size();i++){
                if(seq.get(i)!=(i+1)%k){ok=false;break;}
            }
            if(ok){
                List<Integer> next=new ArrayList<>();
                for(int i=seq.size();i<seq.size()+3;i++) next.add((i+1)%k);
                return build("Modular Cycle (n mod "+k+")","96%","modulus",k,next);
            }
        }
        return null;
    }

    // NEW #39 — Powers mod N  e.g. 2^n mod 7: 2,4,1,2,4,1
    private Map<String,Object> checkPowersModN(List<Integer> seq){
        if(seq.size()<6) return null;
        for(int base=2;base<=5;base++){
            for(int mod=3;mod<=12;mod++){
                boolean ok=true;
                for(int i=0;i<seq.size();i++){
                    long p=(long)Math.pow(base,i+1)%mod;
                    if(seq.get(i)!=p){ok=false;break;}
                }
                if(ok){
                    List<Integer> next=new ArrayList<>();
                    for(int i=seq.size();i<seq.size()+3;i++)
                        next.add((int)((long)Math.pow(base,i+1)%mod));
                    return build("Powers of "+base+" mod "+mod,"95%",
                            "formula",""+base+"^n mod "+mod,next);
                }
            }
        }
        return null;
    }

    // ─────────────────────────────────────────────────────────────────
    //  UNKNOWN
    // ─────────────────────────────────────────────────────────────────

    private Map<String,Object> unknownPattern(){
        Map<String,Object> r=new HashMap<>();
        r.put("pattern","Unknown Pattern");
        r.put("nextValues","--");
        r.put("confidence","40%");
        return r;
    }
}



/**
 * PatternEngine v3.1
 * Detects 40 mathematical sequence patterns + Name Greeting.
 *
 * Pattern Groups:
 *  A. Basic Progressions       (AP, GP, Fibonacci, Constant)
 *  B. Power & Root Numbers     (Square, Cube, Power of 2, Power of 3, Power of N)
 *  C. Number Theory            (Prime, Triangular, Factorial, Pentagonal, Hexagonal, Catalan, Perfect, Squares of Primes)
 *  D. Difference-Based         (Quadratic, Cubic Polynomial)
 *  E. Ratio & Sign Patterns    (Oscillating GP, Harmonic, Arithmetic-Geometric Blend)
 *  F. Structural Patterns      (Alternating Two Values, Repeating Cycle, Interleaved AP, Run-Length Encoded)
 *  G. Additive Variants        (Lucas, Tribonacci, Pell, Padovan)
 *  H. Composite Patterns       (Sum of Squares, Sum of Cubes, Double AP, Absolute Difference, N×Primes)
 *  I. Special Sequences        (Digit Sum, Kolakoski Self-Describing)
 *  J. Remainder & Modular      (Mod-K Cycle, Powers mod N)
 *  K. Name Detection           (Greeting — "Hello <Name> Welcome, Give me a Pattern to Help you")
 */