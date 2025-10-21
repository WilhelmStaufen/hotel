package mvc.hotel.controllers;

import mvc.hotel.DAO.HotelDAO;
import mvc.hotel.models.Hotel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/hotels")
public class HotelController {
    private final HotelDAO hotelDAO;

    @Autowired
    public HotelController(HotelDAO hotelDAO) {
        this.hotelDAO = hotelDAO;
    }

    // Показать все отели
    @GetMapping()
    public String index(Model model) {
        model.addAttribute("hotels", hotelDAO.index());
        return "hotels/index";
    }

    // Показать один отель
    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("hotel", hotelDAO.show(id));
        return "hotels/show";
    }

    // Форма создания отеля
    @GetMapping("/new")
    public String newHotel(@ModelAttribute("hotel") Hotel hotel) {
        return "hotels/new";
    }

    // Создать отель
    @PostMapping()
    public String create(@ModelAttribute("hotel") Hotel hotel) {
        hotelDAO.save(hotel);
        return "redirect:/hotels";
    }

    // Форма редактирования отеля
    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("hotel", hotelDAO.show(id));
        return "hotels/edit";
    }

    // Обновить отель
    @PatchMapping("/{id}")
    public String update(@ModelAttribute("hotel") Hotel hotel,
                         @PathVariable("id") int id) {
        hotelDAO.update(id, hotel);
        return "redirect:/hotels";
    }

    // Удалить отель
    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        hotelDAO.delete(id);
        return "redirect:/hotels";
    }
}