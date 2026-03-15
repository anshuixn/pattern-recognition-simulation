package com.JavaProj01.engine;

import java.util.*;

public class PatternEngine {

    public Map<String,Object> analyze(String input){

        List<Integer> seq = parseInput(input);

        Map<String,Object> result;

        result = checkFibonacci(seq);
        if(result != null) return result;

        result = checkArithmetic(seq);
        if(result != null) return result;

        result = checkGeometric(seq);
        if(result != null) return result;

        result = checkSquare(seq);
        if(result != null) return result;

        result = checkCube(seq);
        if(result != null) return result;

        result = checkPrime(seq);
        if(result != null) return result;

        result = checkTriangular(seq);
        if(result != null) return result;

        result = checkFactorial(seq);
        if(result != null) return result;

        return unknownPattern();
    }

    private List<Integer> parseInput(String input){

        String[] nums = input.split(",");
        List<Integer> seq = new ArrayList<>();

        for(String n : nums){
            seq.add(Integer.parseInt(n.trim()));
        }

        return seq;
    }

    // ---------- Fibonacci ----------
    private Map<String,Object> checkFibonacci(List<Integer> seq){

        if(seq.size() < 3) return null;

        for(int i=2;i<seq.size();i++){
            if(seq.get(i) != seq.get(i-1) + seq.get(i-2)){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int a = seq.get(seq.size()-2);
        int b = seq.get(seq.size()-1);

        for(int i=0;i<3;i++){
            int nextVal = a + b;
            next.add(nextVal);
            a = b;
            b = nextVal;
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Fibonacci Sequence");
        result.put("nextValues",next);
        result.put("confidence","99%");

        return result;
    }

    // ---------- Arithmetic ----------
    private Map<String,Object> checkArithmetic(List<Integer> seq){

        int diff = seq.get(1) - seq.get(0);

        for(int i=1;i<seq.size()-1;i++){
            if(seq.get(i+1) - seq.get(i) != diff){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int last = seq.get(seq.size()-1);

        for(int i=0;i<3;i++){
            last += diff;
            next.add(last);
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Arithmetic Progression");
        result.put("nextValues",next);
        result.put("confidence","97%");

        return result;
    }

    // ---------- Geometric ----------
    private Map<String,Object> checkGeometric(List<Integer> seq){

        int ratio = seq.get(1) / seq.get(0);

        for(int i=1;i<seq.size()-1;i++){
            if(seq.get(i+1) / seq.get(i) != ratio){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int last = seq.get(seq.size()-1);

        for(int i=0;i<3;i++){
            last *= ratio;
            next.add(last);
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Geometric Progression");
        result.put("nextValues",next);
        result.put("confidence","98%");

        return result;
    }

    // ---------- Square ----------
    private Map<String,Object> checkSquare(List<Integer> seq){

        for(int n : seq){
            int root = (int)Math.sqrt(n);
            if(root*root != n){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int lastRoot = (int)Math.sqrt(seq.get(seq.size()-1));

        for(int i=1;i<=3;i++){
            next.add((lastRoot+i)*(lastRoot+i));
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Square Numbers");
        result.put("nextValues",next);
        result.put("confidence","96%");

        return result;
    }

    // ---------- Cube ----------
    private Map<String,Object> checkCube(List<Integer> seq){

        for(int n : seq){
            int root = (int)Math.round(Math.cbrt(n));
            if(root*root*root != n){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int lastRoot = (int)Math.round(Math.cbrt(seq.get(seq.size()-1)));

        for(int i=1;i<=3;i++){
            int v = lastRoot+i;
            next.add(v*v*v);
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Cube Numbers");
        result.put("nextValues",next);
        result.put("confidence","96%");

        return result;
    }

    // ---------- Prime ----------
    private Map<String,Object> checkPrime(List<Integer> seq){

        for(int n : seq){
            if(!isPrime(n)){
                return null;
            }
        }

        List<Integer> next = new ArrayList<>();

        int num = seq.get(seq.size()-1)+1;

        while(next.size()<3){
            if(isPrime(num)){
                next.add(num);
            }
            num++;
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Prime Numbers");
        result.put("nextValues",next);
        result.put("confidence","95%");

        return result;
    }

    private boolean isPrime(int n){

        if(n<=1) return false;

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }

        return true;
    }

    // ---------- Triangular ----------
    private Map<String,Object> checkTriangular(List<Integer> seq){

        int n = 1;

        for(int val : seq){

            int tri = n*(n+1)/2;

            if(val != tri){
                return null;
            }

            n++;
        }

        List<Integer> next = new ArrayList<>();

        for(int i=0;i<3;i++){
            int tri = n*(n+1)/2;
            next.add(tri);
            n++;
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Triangular Numbers");
        result.put("nextValues",next);
        result.put("confidence","95%");

        return result;
    }

    // ---------- Factorial ----------
    private Map<String,Object> checkFactorial(List<Integer> seq){

        int fact = 1;
        int n = 1;

        for(int val : seq){

            fact *= n;

            if(val != fact){
                return null;
            }

            n++;
        }

        List<Integer> next = new ArrayList<>();

        for(int i=0;i<3;i++){
            fact *= n;
            next.add(fact);
            n++;
        }

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Factorial Numbers");
        result.put("nextValues",next);
        result.put("confidence","97%");

        return result;
    }

    // ---------- Unknown ----------
    private Map<String,Object> unknownPattern(){

        Map<String,Object> result = new HashMap<>();

        result.put("pattern","Unknown Pattern");
        result.put("nextValues","--");
        result.put("confidence","40%");

        return result;
    }
}