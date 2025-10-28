      ******************************************************************
      * COPYBOOK EIPD02P1
      * SIZE -   12317
      *
      * CREATED:        05/13/10
      * SERVICE:        PRD2X4 ICC PRODUCER RETRIEVAL
      * OPERATION:      GetProducerWithCommissionRates2X4
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 PD02P1-MSG-REPLY.
        02 PD02P1-GET-PRODUCER-REPLY.
           05 PD02P1-ERROR-DATA.
              10 PD02P1-ERR-CODE                            PIC X(10).
              10 PD02P1-ERR-SVRTY-LVL-CODE                  PIC X(01).
              10 PD02P1-ERR-DESC                            PIC X(255).
              10 PD02P1-ERR-FILLER1                         PIC X(75).
              10 PD02P1-ERR-SRC-ID                          PIC X(50).
              10 PD02P1-ERR-FILLER2                         PIC X(75).
           05 PD02P1-REPLY-DATA.
              10 PD02P1-PROD-FOUND-IND                      PIC X(01).
              10 PD02P1-EXTENDED-PROD.
                 15 PD02P1-PROD-MAIL-ADDR.
                    20 PD02P1-PROD-MAIL-ADDR-LINE1          PIC X(60).
                    20 PD02P1-PROD-MAIL-ADDR-LINE2          PIC X(60).
                    20 PD02P1-PROD-MAIL-ADDR-LINE3          PIC X(60).
                    20 PD02P1-PROD-MAIL-CITY-NAME           PIC X(35).
                    20 PD02P1-PROD-MAIL-CNTY-NAME           PIC X(60).
                    20 PD02P1-PROD-MAIL-ST-PROV-CODE        PIC X(03).
                    20 PD02P1-PROD-MAIL-ST-PROV-NAME        PIC X(60).
                    20 PD02P1-PROD-MAIL-ST-PROV-ABBR        PIC X(04).
                    20 PD02P1-PROD-MAIL-PSTL-ST-ABBR        PIC X(02).
                    20 PD02P1-PROD-MAIL-PSTL-CODE           PIC X(10).
                    20 PD02P1-PROD-MAIL-CNTRY-CODE          PIC X(03).
                    20 PD02P1-PROD-MAIL-CNTRY-NAME          PIC X(19).
                    20 PD02P1-PROD-MAIL-CNTRY-ABBR          PIC X(04).
                    20 PD02P1-PROD-MAIL-ISO-CNTRY-C         PIC X(02).
                    20 PD02P1-PROD-MAIL-LOC-PLACE-C         PIC X(05).
                    20 PD02P1-PROD-MAIL-PO-BOX-IND          PIC X(01).
                    20 PD02P1-PROD-MAIL-FILLER              PIC X(99).
                 15 PD02P1-PROD-NAME                        PIC X(80).
                 15 PD02P1-PROD-NO                          PIC X(07).
                 15 PD02P1-PROD-SUB-NO                      PIC X(05).
                 15 PD02P1-PROD-BR-NO                       PIC X(04).
                 15 PD02P1-PROD-BR-ABBR                     PIC X(03).
                 15 PD02P1-PROD-PHONE-NO                    PIC X(40).
                 15 PD02P1-PROD-ENRLL-OPTS OCCURS 15 TIMES
                           INDEXED BY X-PD02P1-PROD-ENRLL-OPTS.
                    20 PD02P1-PROD-ENRLL-OPT-CODE           PIC X(05).
                    20 PD02P1-PROD-ENRLL-SEL-DATE           PIC X(10).
                    20 PD02P1-PROD-ENRLL-EFF-DATE           PIC X(10).
                    20 PD02P1-PROD-ENRLL-FILLER             PIC X(10).
                 15 PD02P1-PROD-APPT-DATE                   PIC X(10).
                 15 PD02P1-PROD-SPEC-ID-CODE                PIC X(01).
                 15 PD02P1-PROD-ORGANIZ-TYP-CODE            PIC X(01).
                 15 PD02P1-PROD-TYP-CODE                    PIC X(01).
                 15 PD02P1-PROD-ZONE-NO                     PIC X(03).
                 15 PD02P1-COML-DBIL-IND                    PIC X(01).
                 15 PD02P1-PERS-DBIL-IND                    PIC X(01).
                 15 PD02P1-PROD-FILLER                      PIC X(500).
                 15 PD02P1-PROD-COML-CANC-USE-DATE          PIC X(10).
                 15 PD02P1-PROD-COML-CANC-USE-NO            PIC X(07).
                 15 PD02P1-PROD-COML-CANC-USE-SUBN          PIC X(05).
                 15 PD02P1-PROD-PERS-CANC-USE-DATE          PIC X(10).
                 15 PD02P1-PROD-PERS-CANC-USE-NO            PIC X(07).
                 15 PD02P1-PROD-PERS-CANC-USE-SUBN          PIC X(05).
                 15 PD02P1-PROD-BOTH-CANC-USE-DATE          PIC X(10).
                 15 PD02P1-PROD-BOTH-CANC-USE-NO            PIC X(07).
                 15 PD02P1-PROD-BOTH-CANC-USE-SUBN          PIC X(05).
                 15 PD02P1-PERS-PROC-OFF-NO                 PIC X(04).
                 15 PD02P1-COML-PROC-OFF-NO                 PIC X(04).
                 15 PD02P1-PROD-BUSN-ADDR.
                    20 PD02P1-PROD-BUSN-ADDR-LINE1          PIC X(60).
                    20 PD02P1-PROD-BUSN-ADDR-LINE2          PIC X(60).
                    20 PD02P1-PROD-BUSN-ADDR-LINE3          PIC X(60).
                    20 PD02P1-PROD-BUSN-CITY-NAME           PIC X(35).
                    20 PD02P1-PROD-BUSN-CNTY-NAME           PIC X(60).
                    20 PD02P1-PROD-BUSN-ST-PROV-CODE        PIC X(03).
                    20 PD02P1-PROD-BUSN-ST-PROV-NAME        PIC X(60).
                    20 PD02P1-PROD-BUSN-ST-PROV-ABBR        PIC X(04).
                    20 PD02P1-PROD-BUSN-PSTL-ST-ABBR        PIC X(02).
                    20 PD02P1-PROD-BUSN-PSTL-CODE           PIC X(10).
                    20 PD02P1-PROD-BUSN-CNTRY-CODE          PIC X(03).
                    20 PD02P1-PROD-BUSN-CNTRY-NAME          PIC X(19).
                    20 PD02P1-PROD-BUSN-CNTRY-ABBR          PIC X(04).
                    20 PD02P1-PROD-BUSN-ISO-CNTRY-C         PIC X(02).
                    20 PD02P1-PROD-BUSN-LOC-PLACE-C         PIC X(05).
                    20 PD02P1-PROD-BUSN-PO-BOX-IND          PIC X(01).
                    20 PD02P1-PROD-BUSN-FILLER              PIC X(99).
                 15 PD02P1-PROD-CONTACT OCCURS 10 TIMES
                    INDEXED BY X-PD02P1-PROD-CNTCT.
                    20  PD02P1-PROD-CNTCT-TYP-NAME          PIC X(10).
                    20  PD02P1-PROD-CNTCT-PREFIX-NAME       PIC X(08).
                    20  PD02P1-PROD-CNTCT-GIVEN-NAME        PIC X(40).
                    20  PD02P1-PROD-CNTCT-MID-INIT          PIC X(01).
                    20  PD02P1-PROD-CNTCT-SURNAME           PIC X(40).
                    20  PD02P1-PROD-CNTCT-NAME-SUFFIX       PIC X(04).
                    20  PD02P1-PROD-CNTCT-TITLE-NAME        PIC X(20).
                    20  PD02P1-PROD-CNTCT-EMAIL-ADDR        PIC X(50).
                    20  PD02P1-PROD-CNTCT-PHONE-NO          PIC X(40).
                    20  PD02P1-PROD-CNTCT-FAX-NO            PIC X(40).
                    20  PD02P1-PROD-CNTCT-FILLER            PIC X(100).
                 15 PD02P1-COMM-RATES-BY-POL-CATG OCCURS 10 TIMES
                    INDEXED BY X-PD02P1-COMM-RATE.
                    20 PD02P1-PROD-COMM-RATE OCCURS 5 TIMES
                       INDEXED BY X-PD02P1-PROD-RATE.
                       25  PD02P1-PROD-COMM-PLAN-NAME       PIC X(25).
                       25  PD02P1-PRFRD-COMM-RATE-IND       PIC X(01).
                       25  PD02P1-COMM-RATE-EFF-DATE        PIC X(10).
                       25  PD02P1-COMM-RATE                 PIC 9V9999.
                       25  PD02P1-PROD-COMM-FILLER          PIC X(50).
                    20 PD02P1-LOB-NAME                      PIC X(40).
                    20 PD02P1-LOB-TYP-CODE                  PIC X(01).
                    20 PD02P1-ENTRPRS-OWNRSHIP-CODE         PIC X(01).
                    20 PD02P1-POL-TYP-CODE                  PIC X(02).
                    20 PD02P1-POL-TYP-SUB-CODE              PIC X(02).
                    20 PD02P1-MRKTG-PGM-CODE                PIC X(03).
                    20 PD02P1-COMM-RATE-FILLER              PIC X(50).
                 15 PD02P1-COMBINE-PROD-GRP-CODE            PIC X(04).
                 15 PD02P1-COML-STATUS-CODE                 PIC X(01).
                 15 PD02P1-PERS-STATUS-CODE                 PIC X(01).
                 15 PD02P1-CTRSGN-STATUS-CODE               PIC X(01).
                 15 PD02P1-COML-CANC-DATE                   PIC X(10).
                 15 PD02P1-PERS-CANC-DATE                   PIC X(10).
                 15 PD02P1-CTRSGN-CANC-DATE                 PIC X(10).
                 15 PD02P1-MAIN-PROD-IND                    PIC X(01).
                 15 PD02P1-MASTER-PROD-NO                   PIC X(07).
                 15 PD02P1-SUB-MASTER-PROD-NO               PIC X(05).
                 15 PD02P1-EXT-PROD-FILLER                  PIC X(500).
