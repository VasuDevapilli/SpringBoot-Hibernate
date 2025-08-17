package com.excelr;

public class Mobile {
	
		private int mobileNo;
		private String modelName;
		private String  companyName;
		private String  osName;
		private String  ramSize;
		private String  processorName;
		private double price;
		private int imeiNo;
		public Mobile(int mobileNo, String modelName, String companyName, String osName, String ramSize,
				String processorName, double price, int imeiNo) {
			super();
			this.mobileNo = mobileNo;
			this.modelName = modelName;
			this.companyName = companyName;
			this.osName = osName;
			this.ramSize = ramSize;
			this.processorName = processorName;
			this.price = price;
			this.imeiNo = imeiNo;
		}
		public int getMobileNo() {
			return mobileNo;
		}
		public void setMobileNo(int mobileNo) {
			this.mobileNo = mobileNo;
		}
		public String getModelName() {
			return modelName;
		}
		public void setModelName(String modelName) {
			this.modelName = modelName;
		}
		public String getCompanyName() {
			return companyName;
		}
		public void setCompanyName(String companyName) {
			this.companyName = companyName;
		}
		public String getOsName() {
			return osName;
		}
		public void setOsName(String osName) {
			this.osName = osName;
		}
		public String getRamSize() {
			return ramSize;
		}
		public void setRamSize(String ramSize) {
			this.ramSize = ramSize;
		}
		public String getProcessorName() {
			return processorName;
		}
		public void setProcessorName(String processorName) {
			this.processorName = processorName;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public int getImeiNo() {
			return imeiNo;
		}
		public void setImeiNo(int imeiNo) {
			this.imeiNo = imeiNo;
		}
		@Override
		public String toString() {
			return "Mobile [mobileNo=" + mobileNo + ", modelName=" + modelName + ", companyName=" + companyName
					+ ", osName=" + osName + ", ramSize=" + ramSize + ", processorName=" + processorName + ", price="
					+ price + ", imeiNo=" + imeiNo + "]";
		}
		
		

	}


