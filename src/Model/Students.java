package Model;

public class Students {
    private String STD_ID;
    private String STD_NAME;
    private String STD_CITY;
    private String STD_STATE;
    private String STD_AGE;

    public Students(String STD_ID, String STD_NAME, String STD_CITY, String STD_STATE, String STD_AGE) {
        this.STD_ID = STD_ID;
        this.STD_NAME = STD_NAME;
        this.STD_CITY = STD_CITY;
        this.STD_STATE = STD_STATE;
        this.STD_AGE = STD_AGE;
    }

    public Students() {

    }

    public String getSTD_ID() {
        return STD_ID;
    }

    public void setSTD_ID(String STD_ID) {
        this.STD_ID = STD_ID;
    }

    public String getSTD_NAME() {
        return STD_NAME;
    }

    public void setSTD_NAME(String STD_NAME) {
        this.STD_NAME = STD_NAME;
    }

    public String getSTD_CITY() {
        return STD_CITY;
    }

    public void setSTD_CITY(String STD_CITY) {
        this.STD_CITY = STD_CITY;
    }

    public String getSTD_STATE() {
        return STD_STATE;
    }

    public void setSTD_STATE(String STD_STATE) {
        this.STD_STATE = STD_STATE;
    }

    public String getSTD_AGE() {
        return STD_AGE;
    }

    public void setSTD_AGE(String STD_AGE) {
        this.STD_AGE = STD_AGE;
    }

    @Override
    public String toString() {
        return "Students{" +
                "STDID='" + STD_ID + '\'' +
                ", STDNAME='" + STD_NAME + '\'' +
                ", STDSCITY='" + STD_CITY + '\'' +
                ", STDSTATE='" + STD_STATE + '\'' +
                ", STDAGE='" + STD_AGE + '\'' +
                '}';
    }
}
