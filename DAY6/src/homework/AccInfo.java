package homework;

public class AccInfo {
    private String id;
    private String acc;
    private String name;
    public Integer balance;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAcc() {
        return acc;
    }

    public void setAcc(String acc) {
        this.acc = acc;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getBalance() {
        return balance;
    }

    public void setBalance(Integer balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "AccInfo{" +
                "id='" + id + '\'' +
                ", acc='" + acc + '\'' +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                '}';
    }
}
