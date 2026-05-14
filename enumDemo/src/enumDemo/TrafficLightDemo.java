package enumDemo;

public class TrafficLightDemo {
	 enum TrafficLight {

	        RED("STOP"),
	        YELLOW("READY"),
	        GREEN("GO");

	        private String indicatorLight;

	        //constructor
	        TrafficLight(String indicatorLight) {
	            this.indicatorLight = indicatorLight;
	        }

	        //getter 
	        public void getName() {
	            System.out.println(indicatorLight);
	        }

	        //setter
	        public void setName(String indicatorLight) {
	            this.indicatorLight = indicatorLight;
	        }
	    }

	    public static void main(String[] args) {

	        TrafficLight t = TrafficLight.RED;
	        t.getName();

	    }
	
}
