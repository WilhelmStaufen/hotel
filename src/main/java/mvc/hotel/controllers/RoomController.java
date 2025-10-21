package mvc.hotel.controllers;

import mvc.hotel.DAO.RoomDAO;
import mvc.hotel.models.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/room")
public class RoomController {
    private final RoomDAO roomDAO;

    @Autowired
    public RoomController(RoomDAO roomDAO) {
        this.roomDAO = roomDAO;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("rooms", roomDAO.index());
        return "rooms/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("room", roomDAO.show(id));
        return "rooms/show";
    }

    @GetMapping("/new")
    public String newRoom(@ModelAttribute("room") Room room) {
        return "rooms/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("room") Room room) {
        roomDAO.save(room);
        return "redirect:/room";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("room", roomDAO.show(id));
        return "rooms/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("room") Room room,
                         @PathVariable("id") int id) {
        roomDAO.update(id, room);
        return "redirect:/room";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        roomDAO.delete(id);
        return "redirect:/room";
    }
}