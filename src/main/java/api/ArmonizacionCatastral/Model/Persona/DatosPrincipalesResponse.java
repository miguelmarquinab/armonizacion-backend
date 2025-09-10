package api.ArmonizacionCatastral.Model.Persona;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DatosPrincipalesResponse {

    @JsonProperty("list")
    private ResponseList list;

    public ResponseList getList() {
        return list;
    }

    public void setList(ResponseList list) {
        this.list = list;
    }

    public static class ResponseList {

        @JsonProperty("getDatosPrincipalesResponse")
        private GetDatosPrincipalesResponse getDatosPrincipalesResponse;

        @JsonProperty("multiRef")
        private MultiRef multiRef;

        public GetDatosPrincipalesResponse getGetDatosPrincipalesResponse() {
            return getDatosPrincipalesResponse;
        }

        public void setGetDatosPrincipalesResponse(GetDatosPrincipalesResponse getDatosPrincipalesResponse) {
            this.getDatosPrincipalesResponse = getDatosPrincipalesResponse;
        }

        public MultiRef getMultiRef() {
            return multiRef;
        }

        public void setMultiRef(MultiRef multiRef) {
            this.multiRef = multiRef;
        }

        public static class GetDatosPrincipalesResponse {

            @JsonProperty("@encodingStyle")
            private String encodingStyle;

            @JsonProperty("getDatosPrincipalesReturn")
            private GetDatosPrincipalesReturn getDatosPrincipalesReturn;

            public String getEncodingStyle() {
                return encodingStyle;
            }

            public void setEncodingStyle(String encodingStyle) {
                this.encodingStyle = encodingStyle;
            }

            public GetDatosPrincipalesReturn getGetDatosPrincipalesReturn() {
                return getDatosPrincipalesReturn;
            }

            public void setGetDatosPrincipalesReturn(GetDatosPrincipalesReturn getDatosPrincipalesReturn) {
                this.getDatosPrincipalesReturn = getDatosPrincipalesReturn;
            }

            public static class GetDatosPrincipalesReturn {

                @JsonProperty("@href")
                private String href;

                public String getHref() {
                    return href;
                }

                public void setHref(String href) {
                    this.href = href;
                }
            }
        }

        public static class MultiRef {

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getRoot() {
                return root;
            }

            public void setRoot(String root) {
                this.root = root;
            }

            public String getEncodingStyle() {
                return encodingStyle;
            }

            public void setEncodingStyle(String encodingStyle) {
                this.encodingStyle = encodingStyle;
            }

            public String getType() {
                return type;
            }

            public void setType(String type) {
                this.type = type;
            }

            public CodDep getCodDep() {
                return codDep;
            }

            public void setCodDep(CodDep codDep) {
                this.codDep = codDep;
            }

            public CodDist getCodDist() {
                return codDist;
            }

            public void setCodDist(CodDist codDist) {
                this.codDist = codDist;
            }

            public CodProv getCodProv() {
                return codProv;
            }

            public void setCodProv(CodProv codProv) {
                this.codProv = codProv;
            }

            public DdpCiiu getDdpCiiu() {
                return ddpCiiu;
            }

            public void setDdpCiiu(DdpCiiu ddpCiiu) {
                this.ddpCiiu = ddpCiiu;
            }

            public DdpDoble getDdpDoble() {
                return ddpDoble;
            }

            public void setDdpDoble(DdpDoble ddpDoble) {
                this.ddpDoble = ddpDoble;
            }

            public DdpEstado getDdpEstado() {
                return ddpEstado;
            }

            public void setDdpEstado(DdpEstado ddpEstado) {
                this.ddpEstado = ddpEstado;
            }

            public DdpFecact getDdpFecact() {
                return ddpFecact;
            }

            public void setDdpFecact(DdpFecact ddpFecact) {
                this.ddpFecact = ddpFecact;
            }

            public DdpFecalt getDdpFecalt() {
                return ddpFecalt;
            }

            public void setDdpFecalt(DdpFecalt ddpFecalt) {
                this.ddpFecalt = ddpFecalt;
            }

            public DdpFecbaj getDdpFecbaj() {
                return ddpFecbaj;
            }

            public void setDdpFecbaj(DdpFecbaj ddpFecbaj) {
                this.ddpFecbaj = ddpFecbaj;
            }

            public DdpFlag22 getDdpFlag22() {
                return ddpFlag22;
            }

            public void setDdpFlag22(DdpFlag22 ddpFlag22) {
                this.ddpFlag22 = ddpFlag22;
            }

            public DdpIdenti getDdpIdenti() {
                return ddpIdenti;
            }

            public void setDdpIdenti(DdpIdenti ddpIdenti) {
                this.ddpIdenti = ddpIdenti;
            }

            public DdpInter1 getDdpInter1() {
                return ddpInter1;
            }

            public void setDdpInter1(DdpInter1 ddpInter1) {
                this.ddpInter1 = ddpInter1;
            }

            public DdpLllttt getDdpLllttt() {
                return ddpLllttt;
            }

            public void setDdpLllttt(DdpLllttt ddpLllttt) {
                this.ddpLllttt = ddpLllttt;
            }

            public DdpMclase getDdpMclase() {
                return ddpMclase;
            }

            public void setDdpMclase(DdpMclase ddpMclase) {
                this.ddpMclase = ddpMclase;
            }

            public DdpNombre getDdpNombre() {
                return ddpNombre;
            }

            public void setDdpNombre(DdpNombre ddpNombre) {
                this.ddpNombre = ddpNombre;
            }

            public DdpNomvia getDdpNomvia() {
                return ddpNomvia;
            }

            public void setDdpNomvia(DdpNomvia ddpNomvia) {
                this.ddpNomvia = ddpNomvia;
            }

            public DdpNomzon getDdpNomzon() {
                return ddpNomzon;
            }

            public void setDdpNomzon(DdpNomzon ddpNomzon) {
                this.ddpNomzon = ddpNomzon;
            }

            public DdpNumer1 getDdpNumer1() {
                return ddpNumer1;
            }

            public void setDdpNumer1(DdpNumer1 ddpNumer1) {
                this.ddpNumer1 = ddpNumer1;
            }

            public DdpNumreg getDdpNumreg() {
                return ddpNumreg;
            }

            public void setDdpNumreg(DdpNumreg ddpNumreg) {
                this.ddpNumreg = ddpNumreg;
            }

            public DdpNumruc getDdpNumruc() {
                return ddpNumruc;
            }

            public void setDdpNumruc(DdpNumruc ddpNumruc) {
                this.ddpNumruc = ddpNumruc;
            }

            public DdpReacti getDdpReacti() {
                return ddpReacti;
            }

            public void setDdpReacti(DdpReacti ddpReacti) {
                this.ddpReacti = ddpReacti;
            }

            public DdpRefer1 getDdpRefer1() {
                return ddpRefer1;
            }

            public void setDdpRefer1(DdpRefer1 ddpRefer1) {
                this.ddpRefer1 = ddpRefer1;
            }

            public DdpSecuen getDdpSecuen() {
                return ddpSecuen;
            }

            public void setDdpSecuen(DdpSecuen ddpSecuen) {
                this.ddpSecuen = ddpSecuen;
            }

            public DdpTamano getDdpTamano() {
                return ddpTamano;
            }

            public void setDdpTamano(DdpTamano ddpTamano) {
                this.ddpTamano = ddpTamano;
            }

            public DdpTipvia getDdpTipvia() {
                return ddpTipvia;
            }

            public void setDdpTipvia(DdpTipvia ddpTipvia) {
                this.ddpTipvia = ddpTipvia;
            }

            public DdpTipzon getDdpTipzon() {
                return ddpTipzon;
            }

            public void setDdpTipzon(DdpTipzon ddpTipzon) {
                this.ddpTipzon = ddpTipzon;
            }

            public DdpTpoemp getDdpTpoemp() {
                return ddpTpoemp;
            }

            public void setDdpTpoemp(DdpTpoemp ddpTpoemp) {
                this.ddpTpoemp = ddpTpoemp;
            }

            public DdpUbigeo getDdpUbigeo() {
                return ddpUbigeo;
            }

            public void setDdpUbigeo(DdpUbigeo ddpUbigeo) {
                this.ddpUbigeo = ddpUbigeo;
            }

            public DdpUserna getDdpUserna() {
                return ddpUserna;
            }

            public void setDdpUserna(DdpUserna ddpUserna) {
                this.ddpUserna = ddpUserna;
            }

            public DescCiiu getDescCiiu() {
                return descCiiu;
            }

            public void setDescCiiu(DescCiiu descCiiu) {
                this.descCiiu = descCiiu;
            }

            public DescDep getDescDep() {
                return descDep;
            }

            public void setDescDep(DescDep descDep) {
                this.descDep = descDep;
            }

            public DescDist getDescDist() {
                return descDist;
            }

            public void setDescDist(DescDist descDist) {
                this.descDist = descDist;
            }

            public DescEstado getDescEstado() {
                return descEstado;
            }

            public void setDescEstado(DescEstado descEstado) {
                this.descEstado = descEstado;
            }

            public DescFlag22 getDescFlag22() {
                return descFlag22;
            }

            public void setDescFlag22(DescFlag22 descFlag22) {
                this.descFlag22 = descFlag22;
            }

            public DescIdenti getDescIdenti() {
                return descIdenti;
            }

            public void setDescIdenti(DescIdenti descIdenti) {
                this.descIdenti = descIdenti;
            }

            public DescNumreg getDescNumreg() {
                return descNumreg;
            }

            public void setDescNumreg(DescNumreg descNumreg) {
                this.descNumreg = descNumreg;
            }

            public DescProv getDescProv() {
                return descProv;
            }

            public void setDescProv(DescProv descProv) {
                this.descProv = descProv;
            }

            public DescTamano getDescTamano() {
                return descTamano;
            }

            public void setDescTamano(DescTamano descTamano) {
                this.descTamano = descTamano;
            }

            public DescTipvia getDescTipvia() {
                return descTipvia;
            }

            public void setDescTipvia(DescTipvia descTipvia) {
                this.descTipvia = descTipvia;
            }

            public DescTipzon getDescTipzon() {
                return descTipzon;
            }

            public void setDescTipzon(DescTipzon descTipzon) {
                this.descTipzon = descTipzon;
            }

            public DescTpoemp getDescTpoemp() {
                return descTpoemp;
            }

            public void setDescTpoemp(DescTpoemp descTpoemp) {
                this.descTpoemp = descTpoemp;
            }

            public EsActivo getEsActivo() {
                return esActivo;
            }

            public void setEsActivo(EsActivo esActivo) {
                this.esActivo = esActivo;
            }

            public EsHabido getEsHabido() {
                return esHabido;
            }

            public void setEsHabido(EsHabido esHabido) {
                this.esHabido = esHabido;
            }

            @JsonProperty("@id")
            private String id;

            @JsonProperty("@root")
            private String root;

            @JsonProperty("@encodingStyle")
            private String encodingStyle;

            @JsonProperty("@type")
            private String type;

            @JsonProperty("cod_dep")
            private CodDep codDep;

            @JsonProperty("cod_dist")
            private CodDist codDist;

            @JsonProperty("cod_prov")
            private CodProv codProv;

            @JsonProperty("ddp_ciiu")
            private DdpCiiu ddpCiiu;

            @JsonProperty("ddp_doble")
            private DdpDoble ddpDoble;

            @JsonProperty("ddp_estado")
            private DdpEstado ddpEstado;

            @JsonProperty("ddp_fecact")
            private DdpFecact ddpFecact;

            @JsonProperty("ddp_fecalt")
            private DdpFecalt ddpFecalt;

            @JsonProperty("ddp_fecbaj")
            private DdpFecbaj ddpFecbaj;

            @JsonProperty("ddp_flag22")
            private DdpFlag22 ddpFlag22;

            @JsonProperty("ddp_identi")
            private DdpIdenti ddpIdenti;

            @JsonProperty("ddp_inter1")
            private DdpInter1 ddpInter1;

            @JsonProperty("ddp_lllttt")
            private DdpLllttt ddpLllttt;

            @JsonProperty("ddp_mclase")
            private DdpMclase ddpMclase;

            @JsonProperty("ddp_nombre")
            private DdpNombre ddpNombre;

            @JsonProperty("ddp_nomvia")
            private DdpNomvia ddpNomvia;

            @JsonProperty("ddp_nomzon")
            private DdpNomzon ddpNomzon;

            @JsonProperty("ddp_numer1")
            private DdpNumer1 ddpNumer1;

            @JsonProperty("ddp_numreg")
            private DdpNumreg ddpNumreg;

            @JsonProperty("ddp_numruc")
            private DdpNumruc ddpNumruc;

            @JsonProperty("ddp_reacti")
            private DdpReacti ddpReacti;

            @JsonProperty("ddp_refer1")
            private DdpRefer1 ddpRefer1;

            @JsonProperty("ddp_secuen")
            private DdpSecuen ddpSecuen;

            @JsonProperty("ddp_tamano")
            private DdpTamano ddpTamano;

            @JsonProperty("ddp_tipvia")
            private DdpTipvia ddpTipvia;

            @JsonProperty("ddp_tipzon")
            private DdpTipzon ddpTipzon;

            @JsonProperty("ddp_tpoemp")
            private DdpTpoemp ddpTpoemp;

            @JsonProperty("ddp_ubigeo")
            private DdpUbigeo ddpUbigeo;

            @JsonProperty("ddp_userna")
            private DdpUserna ddpUserna;

            @JsonProperty("desc_ciiu")
            private DescCiiu descCiiu;

            @JsonProperty("desc_dep")
            private DescDep descDep;

            @JsonProperty("desc_dist")
            private DescDist descDist;

            @JsonProperty("desc_estado")
            private DescEstado descEstado;

            @JsonProperty("desc_flag22")
            private DescFlag22 descFlag22;

            @JsonProperty("desc_identi")
            private DescIdenti descIdenti;

            @JsonProperty("desc_numreg")
            private DescNumreg descNumreg;

            @JsonProperty("desc_prov")
            private DescProv descProv;

            @JsonProperty("desc_tamano")
            private DescTamano descTamano;

            @JsonProperty("desc_tipvia")
            private DescTipvia descTipvia;

            @JsonProperty("desc_tipzon")
            private DescTipzon descTipzon;

            @JsonProperty("desc_tpoemp")
            private DescTpoemp descTpoemp;

            @JsonProperty("esActivo")
            private EsActivo esActivo;

            @JsonProperty("esHabido")
            private EsHabido esHabido;

            // Getters y Setters para todos los campos
            // Ejemplo de campo con su clase anidada:
            public static class CodDep {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class CodDist {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class CodProv {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpCiiu {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpDoble {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpEstado {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpFecact {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpFecalt {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpFecbaj {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

            }

            public static class DdpFlag22 {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpIdenti {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpInter1 {

                 @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpLllttt {

                 @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpMclase {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpNombre {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
            }

            public static class DdpNomvia {

                 @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
            }

            public static class DdpNomzon {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
            }

            public static class DdpNumer1 {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpNumreg {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpNumruc {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpReacti {

                 @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpRefer1 {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpSecuen {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private int value;
 
                @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
                
                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public int getValue() {
                    return value;
                }

                public void setValue(int value) {
                    this.value = value;
                }

            }

            public static class DdpTamano {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("@nil")
                private boolean nil;
                
                 @JsonProperty("$")
                private String value;

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }
 
              

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DdpTipvia {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                 @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                
              

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpTipzon {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpTpoemp {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private int value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                  
                  

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public int getValue() {
                    return value;
                }

                public void setValue(int value) {
                    this.value = value;
                }

            }

            public static class DdpUbigeo {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                  
                  

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DdpUserna {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DescCiiu {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescDep {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescDist {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescEstado {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                
                  

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescFlag22 {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescIdenti {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescNumreg {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                  @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescProv {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                   @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }
                   
                   

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescTamano {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

            }

            public static class DescTipvia {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private boolean nil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class DescTipzon {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;

                @JsonProperty("@nil")
                private Boolean isNil;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

                public Boolean getIsNil() {
                    return isNil;
                }

                public void setIsNil(Boolean isNil) {
                    this.isNil = isNil;
                }

            }

            public static class DescTpoemp {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private String value;
                
                   @JsonProperty("@nil")
                private boolean nil;

                public boolean isNil() {
                    return nil;
                }

                public void setNil(boolean nil) {
                    this.nil = nil;
                }

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public String getValue() {
                    return value;
                }

                public void setValue(String value) {
                    this.value = value;
                }

            }

            public static class EsActivo {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private boolean value;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isValue() {
                    return value;
                }

                public void setValue(boolean value) {
                    this.value = value;
                }

            }

            public static class EsHabido {

                @JsonProperty("@type")
                private String type;

                @JsonProperty("$")
                private boolean value;

                public String getType() {
                    return type;
                }

                public void setType(String type) {
                    this.type = type;
                }

                public boolean isValue() {
                    return value;
                }

                public void setValue(boolean value) {
                    this.value = value;
                }

            }
        }
    }
}
