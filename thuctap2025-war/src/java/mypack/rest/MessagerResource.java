package mypack.rest;

import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import mypack.entity.Message;

import mypack.entity.User;
import mypack.sessionbean.MessageFacadeLocal;
import mypack.sessionbean.UserFacadeLocal;

@Path("/messages")
public class MessagerResource {

    @EJB
    private MessageFacadeLocal messageFacade;

    @EJB
    private UserFacadeLocal userFacade;

@GET
@Path("/findUser/{phone}")
@Produces(MediaType.APPLICATION_JSON)
public jakarta.ws.rs.core.Response findUserByPhone(@PathParam("phone") String phone) {
    User user = userFacade.findByPhone(phone);
    if (user == null) {
        return jakarta.ws.rs.core.Response
                .status(404)
                .entity("{\"error\": \"User not found\"}")
                .build();
    }
    return jakarta.ws.rs.core.Response.ok(user).build();
}
    // 🔹 Lấy danh sách tin nhắn của user
    @GET
    @Path("/byUser/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Message> getMessagesByUser(@PathParam("userId") int userId) {
        return messageFacade.findByUserId(userId);
    }

    // 🔹 Gửi tin nhắn (tạo mới)
@POST
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public jakarta.ws.rs.core.Response sendMessage(Message msg) {
    try {
        // 🔹 Lấy sender và receiver từ ID
        if (msg.getSender() == null || msg.getSender().getUserID() == null ||
            msg.getReceiver() == null || msg.getReceiver().getUserID() == null) {
            return jakarta.ws.rs.core.Response.status(400)
                    .entity("{\"error\": \"Thiếu senderID hoặc receiverID\"}")
                    .build();
        }

        User sender = userFacade.find(msg.getSender().getUserID());
        User receiver = userFacade.find(msg.getReceiver().getUserID());

        if (sender == null || receiver == null) {
            return jakarta.ws.rs.core.Response.status(404)
                    .entity("{\"error\": \"Sender hoặc receiver không tồn tại\"}")
                    .build();
        }

        msg.setSender(sender);
        msg.setReceiver(receiver);
        msg.setStatus("unread");
        if (msg.getSentTime() == null) {
            msg.setSentTime(new java.util.Date());
        }

        messageFacade.create(msg);

        return jakarta.ws.rs.core.Response
                .status(201)
                .entity("{\"message\": \"Gửi tin nhắn thành công\"}")
                .build();

    } catch (Exception e) {
        e.printStackTrace();
        return jakarta.ws.rs.core.Response.serverError()
                .entity("{\"error\": \"" + e.getMessage() + "\"}")
                .build();
    }
}


    @GET
    @Path("/withSender/{userId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Object[]> getMessagesWithSender(@PathParam("userId") int userId) {
        return messageFacade.findMessagesWithSender(userId);
    }
@GET
@Path("/contacts/{userId}")
@Produces(MediaType.APPLICATION_JSON)
public List<User> getContacts(@PathParam("userId") int userId) {
    return messageFacade.findChatContacts(userId);
}

}
