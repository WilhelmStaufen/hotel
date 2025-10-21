package mvc.hotel.controllers;

import mvc.hotel.DAO.StaffDAO;
import mvc.hotel.models.Staff;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private final StaffDAO staffDAO;

    @Autowired
    public StaffController(StaffDAO staffDAO) {
        this.staffDAO = staffDAO;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("staff", staffDAO.index());
        return "staff/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("staff", staffDAO.show(id));
        return "staff/show";
    }

    @GetMapping("/new")
    public String newStaff(@ModelAttribute("staff") Staff staff) {
        return "staff/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("staff") Staff staff) {
        staffDAO.save(staff);
        return "redirect:/staff";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("staff", staffDAO.show(id));
        return "staff/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("staff") Staff staff,
                         @PathVariable("id") int id) {
        staffDAO.update(id, staff);
        return "redirect:/staff";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        staffDAO.delete(id);
        return "redirect:/staff";
    }
}