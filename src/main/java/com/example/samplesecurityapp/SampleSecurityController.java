package com.example.samplesecurityapp;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SampleSecurityController {
  /**
   * Index page.
   *
   * @param mav ModelAndView
   * @return ModelAndView
   */
  @RequestMapping("/")
  @PreAuthorize("permitAll")
  public ModelAndView index(ModelAndView mav) {
    mav.setViewName("index");
    mav.addObject("title", "Index page");
    mav.addObject("msg", "This is top page.");
    return mav;
  }

  @RequestMapping("/secret")
  @PreAuthorize("isAuthenticated()")
  public ModelAndView secret(ModelAndView mav) {
    mav.setViewName("secret");
    mav.addObject("title", "Secret page");
    mav.addObject("msg", "This is secret page.");
    return mav;
  }

  @RequestMapping("/admin")
  @PreAuthorize("hasRole('ADMIN')")
  public ModelAndView admin(ModelAndView mav) {
    mav.setViewName("index");
    mav.addObject("title", "Admin page");
    mav.addObject("msg", "This is only access ADMIN.");
    return mav;
  }

  @RequestMapping("/login")
  @PreAuthorize("permitAll")
  public ModelAndView login(ModelAndView mav, @RequestParam(value = "error", required = false) String error) {
    mav.setViewName("login");
    System.out.println(error);
    if (error != null) {
      mav.addObject("msg", "ログインに失敗しました。ユーザ名とパスワードを確認してください。");
    } else {
      mav.addObject("msg", "ログインしてください。");
    }
    return mav;
  }

}
