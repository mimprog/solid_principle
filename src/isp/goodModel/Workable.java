package isp.goodModel;

public interface Workable {
    void work();
}

interface Eatable extends Workable {
    void eat();
}
