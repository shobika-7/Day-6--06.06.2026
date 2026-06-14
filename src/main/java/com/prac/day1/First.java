package com.prac.day1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class First{
    @GetMapping("/hello")
    public String display(){
        return "<h1 style=\"color:red\";>hello</h1> " +
                "<p>I am shobi</p>" +
                " <img src=\"https://tse3.mm.bing.net/th/id/OIP.wSX6KbvkcpQOggkqRowLGgHaFF?pid=Api&P=0&h=180\" alt=\"Image\">" +
                " <img src=\"/images/dog1.jpg\" alt=\"Cat Image\">" +
                " <script>function handleclick(){ alert('Doggy');} </script>" +
                "<button onclick='handleclick()'>Click Me!</button>";//or "<h1></h1>"+"<p></p>"
    }


    @GetMapping("/hello/{name}")
    @ResponseBody
    public String display(@PathVariable String name){
        return "hello "+name;
    }

    @GetMapping("/calc/add/{n1}/{n2}")
    @ResponseBody
    public String add(@PathVariable int n1,@PathVariable int n2){
        int res=n1+n2;
        return "Addition: "+ res;
    }
    @GetMapping("/calc/sub/{n1}/{n2}")
    @ResponseBody
    public String sub(@PathVariable int n1,@PathVariable int n2){
        int res=n1-n2;
        return "Sub: "+ res;
    }
    @GetMapping("/calc/mul/{n1}/{n2}")
    @ResponseBody
    public String mul(@PathVariable int n1,@PathVariable int n2){
        int res=n1*n2;
        return "Multiplication: "+ res;
    }
    @GetMapping("/calc/div/{n1}/{n2}")
    @ResponseBody
    public String div(@PathVariable double n1,@PathVariable double n2){
        double res=n1/n2;
        return "Division: "+ res;
    }

    @GetMapping("/cal2/{num1}/{num2}")
    @ResponseBody
    public int display1(@PathVariable int num1,@PathVariable int num2){
        int res = num1+num2;
        return res;
    }
    @GetMapping("/calc/oddeven/{n1}/{n2}")
    @ResponseBody
    public String Oddeven(@PathVariable int n1,@PathVariable int n2){
        int res=n1+n2;
        if(res%2==0){
            return "Even";
        }
        return "Odd";
    }
    @GetMapping("/name/{name}")
    @ResponseBody
    public String myname(@PathVariable String name){
        String s=name.toLowerCase();
        if(s.equals("shobika")){
            return "Its my name.";
        }
        return "I dont know the name.";
    }
    @GetMapping("/climate/{degree}")
    @ResponseBody
    public String climate(@PathVariable int degree){
        if(degree<0){
            return "Shivering";
        }
        else if(degree>=0&&degree<15){
            return "Chill";
        }
        else if(degree>=15&&degree<24){
            return "Happy";
        }
        else if(degree>=24&&degree<30){
            return "Towards Hotter";
        }
        else if(degree>=30&&degree<32){
            return "Hotter";
        }
        else {
            return "OMG";
        }
    }
    @GetMapping("/intro/{name}/{city}/{course}")
    @ResponseBody
    public String intro(@PathVariable String name,@PathVariable String city,@PathVariable String course){
        return "Hello, I am " +name+" , from "+city+",welcome to " + course;
    }
    @GetMapping("/calc/{n1}/{n2}")
    public String calc(@PathVariable int n1,@PathVariable int n2){
        StringBuilder sb=new StringBuilder();
        sb.append("Add: ").append(n1+n2).append("\n");
        sb.append("Sub: ").append(n1-n2).append("\n");
        sb.append("Mul: ").append(n1*n2).append("\n");
        if(n2!=0){
            sb.append("quo: ").append(n1/n2).append("\n");
            sb.append("Rem: ").append(n1+n2).append("\n");
        }
        else{
           sb.append("quo and Rem division by zero not allowed");
        }

        return "<pre>"+sb.toString()+"</pre>"; //<pre> - preserves formatting
    }

}
