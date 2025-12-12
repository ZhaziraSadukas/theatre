package com.example.theatre.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class CustomErrorController implements ErrorController {

	@RequestMapping("/error")
	public String handleError(HttpServletRequest request, Model model) {
		Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
		Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
		Object exception = request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);

		if (status != null) {
			Integer statusCode = Integer.valueOf(status.toString());
			
			if (statusCode == HttpStatus.NOT_FOUND.value()) {
				model.addAttribute("errorMessage", "Бет табылмады");
				return "error";
			} else if (statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
				String errorMsg = "Сервер қатесі";
				if (exception != null && exception instanceof Exception) {
					Exception ex = (Exception) exception;
					if (ex.getMessage() != null && ex.getMessage().contains("commit")) {
						errorMsg = "Дерекқор операциясы сәтсіз аяқталды. Қайталап көріңіз.";
					} else if (ex.getMessage() != null && ex.getMessage().contains("rollback")) {
						errorMsg = "Операция кері қайтарылды. Қайталап көріңіз.";
					}
				}
				model.addAttribute("errorMessage", errorMsg);
				return "error";
			}
		}

		model.addAttribute("errorMessage", "Белгісіз қате орын алды");
		return "error";
	}
}

