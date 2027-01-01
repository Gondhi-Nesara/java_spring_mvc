package bookManagment.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import bookManagment.Dao.BookDao;
import bookManagment.Dto.Book;

@Controller
public class MyController {
	
	@RequestMapping("/addBook")
	@ResponseBody
	
	public String insert(@ModelAttribute Book book) {
		BookDao bookDao=new BookDao();
		bookDao.insert(book);
		return "add aythhu wapus hogu";
		
	}
	
	@RequestMapping("/fid")

	public ModelAndView fetchById(@ModelAttribute Book book) {
		BookDao bookDao=new BookDao();
		Book b=bookDao.fetchByid(book.getId());
		System.out.println(b);
		 ModelAndView modelAndView=new ModelAndView("fetch1.jsp");
		 modelAndView.addObject("data",b);
		 return modelAndView;
		}
	@RequestMapping("/did")
  @ResponseBody
	public String deleteById(@ModelAttribute Book book) {
		BookDao bookDao=new BookDao();
		bookDao.deleteById(book.getId());
		return "value deleted";
		
	}
	
	@RequestMapping("/bookList")
	@ResponseBody
	public ModelAndView fetchAll() {
		BookDao bookDao=new BookDao();
		List<Book> b=bookDao.fetchall();
		ModelAndView modelAndView=new ModelAndView("bookList.jsp");
		modelAndView.addObject("data",b);
		return modelAndView;
		
	}
	
	
	@RequestMapping("/dall")
	@ResponseBody
	public String deleteAll() {
		BookDao bookDao=new BookDao();
		String b=bookDao.deleteAll();
		return b;
	}
	
	@RequestMapping("/update")
	
	public ModelAndView edit(@ModelAttribute Book book) {
	    BookDao bookdao = new BookDao();
	    bookdao.edit(book);
	    
	    List<Book> list = bookdao.fetchall();
	    ModelAndView modelAndView = new ModelAndView("bookList.jsp");
	    modelAndView.addObject("data", list);
	    return modelAndView;
	}

}
