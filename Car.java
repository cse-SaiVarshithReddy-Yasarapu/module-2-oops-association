public class Car {
	private String brand;
	private String color;
	private String make;
	private double price;
	public Car(String brand,String color,String make,double price){
		this.brand=brand;
		this.color=color;
		this.make=make;
		this.price=price;
	}
		
	private Engine e1=new Engine(1000,6,500);
	MediaPlayer mediaPlayer;

	public String getBrand(){
		return brand;
	}
	public Engine getEngine(){
		return e1;
	}
	public String getColor(){
		return color;
	}
	public String getMake(){
		return make;
	}
	public double getPrice(){
		return price;
	}

	public void setCar(String brand, String color,String make,double price){
		this.brand=brand;
		this.color=color;
		this.make=make;
		this.price=price;
	}

	public void setMediaPlayer(MediaPlayer mediaPlayer){
		this.mediaPlayer=mediaPlayer;
	}
	public MediaPlayer getMediaPlayer(){
		return mediaPlayer;
	}
	public void displayCarInfo(){
        System.out.println("Car Details");
        System.out.println("---------------");
        System.out.println("Brand "+getBrand());
        System.out.println("Make "+getMake());
        System.out.println("Price "+getPrice());
        System.out.println("Color "+getColor());
    }



}