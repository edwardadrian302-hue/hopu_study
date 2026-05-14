package com.hp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        List<Student> list=new ArrayList<>();
        list.add(new Student("张三",22,"男"));
        list.add(new Student("李四",18,"男"));
        list.add(new Student("王五",26,"女"));
        list.add(new Student("赵六",21,"女"));
        list.add(new Student("秦齐",32,"男"));
        //1.遍历集合
        list.forEach((s)->{
            System.out.println(s);
        });

        System.out.println("=============================");
        //2.排序
        //这个是从小到大（年龄）
        //Collections.sort(list,(s1,s2)->s1.getAge()-s2.getAge());
        //这个是从小到大（字符串）
        //Collections.sort(list,(s1,s2)->s1.getName().compareTo(s2.getName()));
        //Comparator<Object> compare = Collator.getInstance(java.util.Locale.CHINA);

        //这个是从大到小（年龄）
        Collections.sort(list,(s1,s2)->s2.getAge()-s1.getAge());
        list.forEach((s)->{
            System.out.println(s);
        });

        System.out.println("=============================");
        //3.筛选  4.多重筛选+遍历
        list.stream().filter((s)->(s.getAge()>20))
                .filter((s)->(s.getName().startsWith("张")))
                .forEach((x)-> System.out.println(x));


        System.out.println("=============================");
        //5.筛选+收集
        List<Student> list1 = list.stream().filter((s) -> s.getSex().contains("男"))
                .collect(Collectors.toList());
        list1.forEach((s)-> System.out.println(s));

        System.out.println("=============================");
        //6.转换
        list.stream().map((s)->{ s.setAge(s.getAge()+1);
            return s;}).forEach((s)-> System.out.println(s));


        System.out.println("=============================");
        //7.合并
        List<Integer> listInt=new ArrayList<>();
        listInt.add(new Integer(100));
        listInt.add(new Integer(100));
        listInt.add(new Integer(100));
        listInt.add(new Integer(100));
        listInt.add(new Integer(100));
        Integer sum = listInt.stream().reduce((i1, i2) -> i1 + i2).get();
        System.out.println(sum);

        System.out.println("=============================");
        //8.限制
        list.sort((s1,s2)->s2.getAge()-s1.getAge());
        //年龄最大的三个人
        list.stream().limit(3).forEach((s)-> System.out.println(s));

        System.out.println("=============================");
        //9.返回最大值
        Student student = list.stream().max((s1, s2) -> s1.getAge() - s2.getAge()).get();
        System.out.println(student);
    }
}
