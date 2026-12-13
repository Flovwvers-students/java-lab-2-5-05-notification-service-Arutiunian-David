package notifications;

public class SmsChannel implements NotificationChannel {
    @Override
    public String id() {
        return "SMS";
    }

    @Override
    public void send(User user, String message) {
        if (user == null || user.getPhone() == null || user.getPhone().isBlank()) {
            throw new NotificationDeliveryException("отсутствует номер телефона");
        }
        System.out.println(user.getName() + ", SMS — доставлено. (Кому: " + user.getPhone() + ")");
    }
}
