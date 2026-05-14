package com.hopu.mybatis;

import com.hopu.mybatis.dao.BookMapper;
import com.hopu.mybatis.dao.impl.BookMapperImpl;
import com.hopu.mybatis.entity.TbBook;
import com.hopu.mybatis.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class BookMapperTest {

    @Test
    public void testAddBook(){
        SqlSession sqlSession = MyBatisUtil.getSession();
        //通过会话得到接口的实现（通过动态代理实现）
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        //使用接口
        mapper.add(new TbBook(0,"MyBatis入门到放弃2",99.9,
                "恒哥","2019-12-16","xx.jpg"));
        //提交事务
        sqlSession.commit();
    }

    @Test
    public void testSelectBook(){
        SqlSession sqlSession = MyBatisUtil.getSession();
        //通过会话得到接口的实现（通过动态代理实现）
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        //使用接口
        TbBook tbBook = mapper.selectById(3L);
        List<TbBook> tbBooks = mapper.selectAll();

        System.out.println("查询书籍"+tbBook);
        System.out.println("查询全部书籍"+tbBooks);
        //关闭会话
        MyBatisUtil.closeSession();
    }

    @Test
    public void testSelectByBook(){
        SqlSession sqlSession = MyBatisUtil.getSession();
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        TbBook book = new TbBook();
        book.setBookName("入门");
//        book.setBookAuthor("恒哥");
//        book.setBookPrice(99.9);
        List<TbBook> tbBooks = mapper.selectByBook(book);
        for(TbBook book1 : tbBooks){
            System.out.println(book1);
        }
    }

    @Test
    public void testUpdateBook(){
        SqlSession sqlSession = MyBatisUtil.getSession();
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        TbBook book = new TbBook();
        book.setBookId(59);
        book.setBookAuthor("张哥");
        book.setBookPrice(88.8);
        mapper.update(book);
        sqlSession.commit();
    }

    @Test
    public void testSelectBookByAuthorNames(){
        SqlSession sqlSession = MyBatisUtil.getSession();
        BookMapper mapper = sqlSession.getMapper(BookMapper.class);
        List<String> names = new ArrayList<>();
        names.add("恒哥");
        names.add("吴承恩");
        List<TbBook> tbBooks = mapper.selectByAuthorNames(names);
        for(TbBook book1 : tbBooks){
            System.out.println(book1);
        }
    }
}
