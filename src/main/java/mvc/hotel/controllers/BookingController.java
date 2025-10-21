package mvc.hotel.controllers;

import mvc.hotel.DAO.BookingDAO;
import mvc.hotel.models.Booking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/booking")
public class BookingController {

    private final BookingDAO bookingDAO;

    @Autowired
    public BookingController(BookingDAO bookingDAO) {
        this.bookingDAO = bookingDAO;
    }

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("bookings", bookingDAO.index());
        return "booking/index";
    }

    @GetMapping("/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("booking", bookingDAO.show(id));
        return "booking/show";
    }

    @GetMapping("/new")
    public String newBooking(@ModelAttribute("booking") Booking booking) {
        return "booking/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("booking") Booking booking) {
        bookingDAO.save(booking);
        return "redirect:/booking";
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("booking", bookingDAO.show(id));
        return "booking/edit";
    }

    @PatchMapping("/{id}")
    public String update(@ModelAttribute("booking") Booking booking,
                         @PathVariable("id") int id) {
        bookingDAO.update(id, booking);
        return "redirect:/booking";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id) {
        bookingDAO.delete(id);
        return "redirect:/booking";
    }

}