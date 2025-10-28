      ******************************************************************
      * COPYBOOK EIPD06P1
      * SIZE -   12661
      *
      * CREATED:        06/06/17
      * SERVICE:        PRD6X1     MQ Cobol Producer Cross Reference
      *                            Retrieval Service
      * OPERATION:      GetProducerCrossReference
      ******************************************************************
       01 PD06P1-MSG-REPLY.
        02 PD06P1-GET-PROD-XREF-REPLY.
           05 PD06P1-REPLY-STATUS.
              10 PD06P1-STATUS-CODE                       PIC X(01).
              10 PD06P1-ERR-MSG-CNT                       PIC 9(04).
              10 PD06P1-ERR-DATA OCCURS 25 TIMES
                 INDEXED BY X-PD06P1-ERR-DATA.
                 15 PD06P1-ERR-CODE                       PIC X(10).
                 15 PD06P1-ERR-SVRTY-LVL-CODE             PIC X(01).
                 15 PD06P1-ERR-DESC                       PIC X(255).
                 15 PD06P1-ERR-FILLER1                    PIC X(75).
                 15 PD06P1-ERR-SRC-ID                     PIC X(50).
                 15 PD06P1-ERR-FILLER2                    PIC X(75).
           05 PD06P1-REPLY-DATA.
              10 PD06P1-PROD-XREF.
                 15 PD06P1-PROD-BR.
                    20 PD06P1-PROD-BRNCH-ABBR         PIC X(03).
                    20 PD06P1-PROD-BRNCH-NAME         PIC X(14).
                    20 PD06P1-PROD-BRNCH-CODE         PIC X(02).
                    20 PD06P1-PROD-BRNCH-NO           PIC X(04).
                 15 PD06P1-PHYS-LOC-ADDRESS.
                    20 PD06P1-LOC-ADDR-LINE-1          PIC X(60).
                    20 PD06P1-LOC-ADDR-LINE-2          PIC X(60).
                    20 PD06P1-LOC-ADDR-LINE-3          PIC X(60).
                    20 PD06P1-CITY-NAME                     PIC X(35).
                    20 PD06P1-CNTY-NAME                     PIC X(60).
                    20 PD06P1-ST-PROV-CODE                  PIC X(03).
                    20 PD06P1-ST-PROV-NAME                  PIC X(60).
                    20 PD06P1-ST-PROV-ABBR                  PIC X(04).
                    20 PD06P1-PSTL-ST-ABBR                  PIC X(02).
                    20 PD06P1-PSTL-CODE                     PIC X(10).
                    20 PD06P1-CNTRY-CODE                    PIC X(03).
                    20 PD06P1-CNTRY-NAME                    PIC X(50).
                    20 PD06P1-CNTRY-ABBR                    PIC X(04).
                    20 PD06P1-ISO-CNTRY-C                   PIC X(02).
                    20 PD06P1-LOC-PLACE-C                   PIC X(05).
                    20 PD06P1-PO-BOX-IND                    PIC X(01).
                    20 PD06P1-ZIP4-CODE                     PIC X(04).
                    20 PD06P1-PO-BOX-NO                     PIC X(12).
                    20 PD06P1-ZIP-FRST-5-CODE               PIC X(05).
                    20 PD06P1-FILLER                        PIC X(99).
                 15 PD06P1-TAX-ID-NO                   PIC X(09).
                 15 PD06P1-CHB-PROD-NO                 PIC X(07).
                 15 PD06P1-CHB-PROD-SUB-NO             PIC X(05).
                 15 PD06P1-CHB-PROD-APPT-STAT-CODE     PIC X(01).
                 15 PD06P1-CHB-COMB-PROD-GRP-CODE      PIC X(02).
                 15 PD06P1-CHB-PROD-SPEC-ID-CODE       PIC X(03).
                 15 PD06P1-PAS-SRC-PROD-CODE           PIC X(06).
                 15 PD06P1-PAS-MST-PROD-CODE           PIC X(06).
                 15 PD06P1-PAS-NATL-PROD-CODE          PIC X(06).
                 15 PD06P1-PAS-PROD-STATUS-DESC        PIC X(60).
                 15 PD06P1-PAS-NORML-MRKTG-ADMN-CD     PIC X(03).
                 15 PD06P1-PAS-PROD-CATGY-CODE         PIC X(06).
                 15 PD06P1-FORMER-PROD-NAME            PIC X(60).
                 15 PD06P1-PROD-PMRY-CNTRCT-NAME       PIC X(80).
                 15 PD06P1-PROD-CNTRCTD-NAME           PIC X(80).
                 15 PD06P1-PAS-CATGY-GRP-CODE          PIC X(03).
                 15 PD06P1-PMS-SRC-PROD-CODE           PIC X(07).
              10 PD06P1-FILLER                         PIC X(100).
