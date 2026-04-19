// Kotlin Programing Reviews


fun test(){
    println("Hello world!");
}

fun add(a:Int, b:Int): Int{
    return a+b;
}

fun sub(a:Int, b: Int): Int{
    return a-b;
}
fun mul(a:Int, b:Int):Int{
    return a*b;
}
fun div(a: Double, b: Double): Double{
    return a/b;
}

fun main(){
    // 1. store data
    val id = 101;
    val name = "Un virak";
    val role = "IT";
    val address = "PP";

    // 2/ Input and output
    println("Enter your username :");
    val username = readln();
    val password = readln().toInt();
    println("Enter your password :");
    println("Username & Password : $username,$password");
    println("$id, $name, $role, $address");

    test()

    val result_1 = add(10,4);
    val result_2 = sub(3,5);
    val result_3 = mul(4,5);
    val result_4 = div(22.4,4.2);
    println(result_1);
    println(result_2);
    println(result_3);
    println(result_4);

    //Loop -> For loop -> while loop -> do while loop - nested loop
    for(i in 1..10){
        println(i)
    }

    for(j in 1..20 step 2){
        println(j);
    }
    for(i in 10 downTo 1){
        println(i);
    }

    for( i in 10 until 20 step 2){
        println(i);
    }

    var f = 1;

    while(f<=20){
        println(f);
        f++;
    }
    var g = 1;
    while(g<=50){
        println("I Love you!");
        g ++;
    }

    var z = 1;
    do {
        println(z);
        z+=2;
    }while(z<=50);

    for(i in 1..10){
        for(j in 1..10){
            println("$i, $j");
        }
    }

    // conditional statement
    val temperature = 30;
    if (temperature > 30){
        println("This temperature is hot!");
    }else{
        println("This temperature is cool!");
    }

    val mark =82;
    if(mark >=90 && mark <=100){
        println("Grade A");
    }else if(mark >=80 && mark <=90){
        println("Grade B");
    }else if(mark >=70 && mark <=80){
        println("Grade C");
    }else if(mark >=60 && mark <=70){
        println("Grade D");
    }else if (mark >=50 && mark<=60){
        println("Grade E");
    }else{
        println("Grade F");
    }

    val day = 2;
    when(day){
        1 -> println("Monday")
        2 -> println("Tuesday")
        3 -> println("Wednesday")
        4 -> println("Thursday")
        5 -> println("Friday")
        6 -> println("Saturday")
        7 -> println("Sunday")
    }

    // List
    val number = listOf<Int>(12,25,35,34,3,45,63); // size = 7 elements
    println(number[5]+number[1]);
    println(number[0]);
    println(number[5]);
    println(number[4]);

    val n = number.size;
    println(n);

    val nm = listOf(1,2,4,563,43,5,5);
    println(nm);

    for (a in nm){
        println(a);
    }

    val arr = arrayOf(4,2,44,24,54,66,353,53);
    println(arr[2]);
    println(arr[5]);

    val check = arrayListOf<Double>(1.4,33.4,3.54,3.4,54.3);
    println(check);

    for( j in check){
        println(j);
    }

    // Null safety
    val email : String ? = null; // Non nullable
    val phone : Int ? = 32423;
    val province : String ? =null;

    // OOP Conceptuals

    val e = Employee();
    e.id;
    e.name;
    e.age;
    e.setName("Un virak");
    e.setId(111);
    e.setAge(18);


}


class Employee{
    val id : Int = 0;
    val name : String = "Un virak";
    val age : Int = 18;

    init {
        this.id;
        this.name;
        this.age;
    }

    fun setName(name : String): String{
        return name;
    }
    fun setAge(age : Int):Boolean{
        return false;
    }
    fun setId(id : Int):Int{
        return id;
    }

    fun display(){
        println("ID : $id");
        println("Name : $name");
        println("Age : $age");
    }


}


class Student{
    val id : Int = 0;
    val name : String = "Un virak";

    // Constructor -> Primary constructor and Secondary constructor
    class Student(id:Int, name : String){

    }
}

open class Animal{
    val color : String = "Blue";
    fun sound(){
        println("Animal make a sound !");
    }
}

class Cat : Animal(){
    fun bark(){
        println("DOg wof wof");
    }
}

// Methods overriding
open class Bird{
    open fun sound(){
        println("Make a sound!");
    }
}

class Monkey : BirdI(){
    override  fun sound(){
        println("Jib jib!");
    }
}
