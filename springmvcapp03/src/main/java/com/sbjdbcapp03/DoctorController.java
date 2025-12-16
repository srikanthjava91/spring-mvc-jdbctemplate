package com.sbjdbcapp03;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class DoctorController {

	@Autowired
	DoctorDAO doctordao;

	@RequestMapping(value = { "/", "/index" })
	public String home(Model model) {
		List<Doctor> list = doctordao.getListOfDoctors();
		model.addAttribute("doclist", list);
		return "index";
	}

	@RequestMapping("/doctorform")
	public String showForm(Model model) {
		model.addAttribute("doctor", new Doctor());
		return "add_doctor";
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public String addDoctor(@ModelAttribute("doctor") Doctor d) {
		doctordao.insert(d);
		return "redirect:/index";
	}

	@RequestMapping(value = "editdoctorform/{id}")
	public String showEditForm(@PathVariable("id") Integer id, Model model) {

		Doctor doctor = doctordao.getDoctorById(id);
		model.addAttribute("doctor", doctor);
		return "update_doctor";
	}

	@RequestMapping(value = "editdoctorform/update", method = RequestMethod.POST)
	public String updateDoctor(@ModelAttribute("doctor") Doctor d) {
		doctordao.update(d);
		return "redirect:/index";
	}

	@RequestMapping(value = "deletedoctor/{id}")
	public String deleteDoctor(@PathVariable("id") Integer id, Model model) {
		doctordao.delete(id);
		return "redirect:/index";
	}
}
