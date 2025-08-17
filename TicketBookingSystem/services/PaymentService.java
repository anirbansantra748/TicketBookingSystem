// package TicketBookingSystem.services;

// import java.util.List;

// import TicketBookingSystem.models.Event;
// import TicketBookingSystem.models.Ticket;

// public class PaymentService {
//     public boolean processPayment(String userId,double amount,Event event,String ticketId,List<Ticket> tickets ) {
//         if(amount <= 0) {
//             System.out.println("Invalid payment amount for User: " + userId + ", Ticket: " + ticketId);
//             return false; // Invalid payment
//         }
//         //same user
//         if(userId == null || userId.isEmpty()) {
//             System.out.println("Invalid user ID for payment processing.");
//             return false; // Invalid user
//         }

//         if(event.getTotalSeats() <= 0){
//             System.out.println("No seats available for the event: " + event.getEventName());
//             return false; // No seats available
//         }


//     }
//     public boolean refundPayment(String userId, String ticketId) {
//         // Simulate payment refund
//         System.out.println("Refunding payment for User: " + userId + ", Ticket: " + ticketId);
//         // In a real application, this would integrate with a payment gateway
//         return true; // Refund successful
//     }
// }
