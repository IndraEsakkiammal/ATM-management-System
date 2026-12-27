public class account {

    int accNum = 0;
    String name;
    int initialSaving = 0;

    public account(int id) {
        this.accNum = id;
    }

    public int deposit(int amt) {
        int total = initialSaving + amt;
        initialSaving = total;
        return total;
    }

    public int withdraw(int amt) {
        if (amt>0 && initialSaving >= amt) {
            int draw = initialSaving - amt;
            initialSaving = draw;
            return draw;
        }
        return -1;
    }

}
