public class CarStoppedException extends Exception {
  public static final long serialVersionUID = 1L;

  public CarStoppedException() {

  }

  public CarStoppedException(String errorMsg) {
    super(errorMsg);
  }

}
