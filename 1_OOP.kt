class Employee{
     private var name : String = "Unknown";

    fun setName(name : String){
        this.name = name;
    }
    fun getName() : String{
        return this.name;
    }

}

class Staff{
    private var role : String = "Mobile Apps developments";

    class People(var role : String){
        init {
            this.role = role;
        }
    }
    fun setRole(role : String){
        this.role = role;
    }
    fun getRole(): String{
        return this.role;
    }
}

fun main(){
    // OOP Conceptual

    val emp = Employee();
    emp.setName("Un virak");
    println(emp.getName());
    val s = Staff();
    s.setRole("Admin");
    println(s.getRole())


}
