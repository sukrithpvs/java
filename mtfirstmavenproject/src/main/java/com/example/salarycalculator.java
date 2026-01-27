package com.example;

public class salarycalculator {
    public int calsal(char grade){

        int basic=10000;
        int finalsalary=0;
        if(grade=='A'){
            finalsalary=basic+(basic*10/100);
        }
        else if(grade =='B'){
            finalsalary=basic+(basic*20/100);
        }
        return finalsalary;

    }

    public int callaeve(int lt){
        if(lt>34){
            return 0;
        } else  {
            int ll=(34-lt);
            return ll;

        }

    }

}
