package mvc.hotel.controllers;

import mvc.hotel.DAO.PositionDAO;
import mvc.hotel.DAO.QuestDAO;
import mvc.hotel.models.Position;
import mvc.hotel.models.Quest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quest")
public class QuestController {

    private final QuestDAO questDAO;

    @Autowired
    public QuestController(QuestDAO questDAO) {
        this.questDAO = questDAO;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("quests", questDAO.index());
        return "quests/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("quest", questDAO.show(id));
        return "quests/show";
    }

    @GetMapping("/new")
    public String newPosition(@ModelAttribute("quest") Quest quest) {
        return "quests/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("quest") Quest quest) {
        questDAO.save(quest);
        return "redirect:/quest";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("quest", questDAO.show(id));
        return "quests/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("quest") Quest quest,
                         @PathVariable("id") int id) {
        questDAO.update(id, quest);
        return "redirect:/quest";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        questDAO.delete(id);
        return "redirect:/quest";
    }
}