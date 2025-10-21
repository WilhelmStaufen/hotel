package mvc.hotel.controllers;

import mvc.hotel.DAO.PositionDAO;
import mvc.hotel.models.Position;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/position")
public class PositionController {

    private final PositionDAO positionDAO;

    @Autowired
    public PositionController(PositionDAO positionDAO) {
        this.positionDAO = positionDAO;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("positions", positionDAO.index());
        return "positions/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("position", positionDAO.show(id));
        return "positions/show";
    }

    @GetMapping("/new")
    public String newPosition(@ModelAttribute("position") Position position) {
        return "positions/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("position") Position position) {
        positionDAO.save(position);
        return "redirect:/position";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("position", positionDAO.show(id));
        return "positions/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("position") Position position,
                         @PathVariable("id") int id) {
        positionDAO.update(id, position);
        return "redirect:/position";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        positionDAO.delete(id);
        return "redirect:/position";
    }
}