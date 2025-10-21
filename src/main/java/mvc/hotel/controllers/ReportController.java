package mvc.hotel.controllers;

import mvc.hotel.DAO.RoomDAO;
import mvc.hotel.DAO.BookingDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final RoomDAO roomDAO;
    private final BookingDAO bookingDAO;


    @Autowired
    public ReportController(RoomDAO roomDAO, BookingDAO bookingDAO) {
        this.roomDAO = roomDAO;
        this.bookingDAO = bookingDAO;
    }

    @GetMapping("/free-rooms")
    public String showFreeRoomsPage(@RequestParam(value = "date", required = false) String date, Model model) {
        // Если дата передана - показываем свободные номера
        if (date != null && !date.isEmpty()) {
            model.addAttribute("freeRooms", roomDAO.getFreeRoomsOnDate(date));
            model.addAttribute("selectedDate", date);
        }

        return "reports/free-rooms";
    }
    @GetMapping("/booking-stats")
    public String showBookingStats(@RequestParam(value = "startDate", required = false) String startDate,
                                   @RequestParam(value = "endDate", required = false) String endDate,
                                   Model model) {

        if (startDate != null && endDate != null && !startDate.isEmpty() && !endDate.isEmpty()) {
            model.addAttribute("statistics", bookingDAO.getBookingStatistics(startDate, endDate));
            model.addAttribute("startDate", startDate);
            model.addAttribute("endDate", endDate);
        }

        return "reports/booking-stats";
    }

    @GetMapping("/top-guests")
    public String showTopGuests(Model model) {
        model.addAttribute("topGuests", bookingDAO.getTopGuests());
        return "reports/top-guests";
    }

    @GetMapping
    public String reportsIndex() {
        return "reports/index";
    }
}