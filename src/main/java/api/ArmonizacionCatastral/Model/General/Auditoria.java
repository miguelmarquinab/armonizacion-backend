package api.ArmonizacionCatastral.Model.General;

import java.util.Date;

import lombok.Data;
@Data
public class Auditoria {
	private String usuReg;
	private String usuMod;
	private Date fecReg;
	private Date fecMod;
	private Boolean estado;
	public String getUsuReg() {
		return usuReg;
	}
	public String getUsuMod() {
		return usuMod;
	}
	public Date getFecReg() {
		return fecReg;
	}
	public Date getFecMod() {
		return fecMod;
	}
	public Boolean getEstado() {
		return estado;
	}
	public void setUsuReg(String usuReg) {
		this.usuReg = usuReg;
	}
	public void setUsuMod(String usuMod) {
		this.usuMod = usuMod;
	}
	public void setFecReg(Date fecReg) {
		this.fecReg = fecReg;
	}
	public void setFecMod(Date fecMod) {
		this.fecMod = fecMod;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	
	
}
