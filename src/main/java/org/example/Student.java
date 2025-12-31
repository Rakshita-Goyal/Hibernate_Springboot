 package org.example;

 import jakarta.persistence.Entity;
 import jakarta.persistence.GeneratedValue;
 import jakarta.persistence.GenerationType;
 import jakarta.persistence.Id;

 @Entity
class Student{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String tech;

    public void setId(int id){
    this.id=id;
    }
    public int getId(){
        return id;
    }

    public void setName(String name){
    this.name=name;
    }

    public String getName(){
        return name;
    }

    public void setTech(String tech){
        this.tech=tech;
    }
    public String getTech(){
        return tech;
    }

     @Override
     public String toString() {
         return "Student{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 ", tech='" + tech + '\'' +
                 '}';
     }

}