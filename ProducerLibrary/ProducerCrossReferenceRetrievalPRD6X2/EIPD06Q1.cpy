      ******************************************************************
      * COPYBOOK EIPD06Q1
      * SIZE -   644
      *
      * CREATED:        06/06/17
      * SERVICE:        PRD6X1     MQ Cobol Producer Cross Reference
      *                            Retrieval Service
      * OPERATION:      GetProducerCrossReference
      ******************************************************************
       01 PD06Q1-MSG-REQUEST.
        02 PD06Q1-GET-PROD-XREF-RQST.
           05 PD06Q1-HEADER.
              10 PD06Q1-OPERATION-NAME              PIC X(48).
              10 PD06Q1-USER-ID                     PIC X(08).
              10 PD06Q1-SRC-SYS-CODE                PIC X(02).
              10 PD06Q1-FILLER1                     PIC X(150).
           05 PD06Q1-REQUEST-DATA.
              10 PD06Q1-ADDL-OPTIONS-TXT OCCURS 10 TIMES
                    INDEXED BY X-PD06Q1-ADDL-OPTIONS-TXT.
                 15 PD06Q1-ADDL-OPTION-TXT          PIC X(25).
              10 PD06Q1-CHB-PROD-NO                 PIC X(07).
              10 PD06Q1-CHB-PROD-SUB-NO             PIC X(05).
              10 PD06Q1-PAS-SRC-PROD-CODE           PIC X(06).
              10 PD06Q1-PAS-PROD-CATGY-CODE         PIC X(06).
              10 PD06Q1-TAX-ID-NO                   PIC X(09).
              10 PD06Q1-CITY-NAME                   PIC X(35).
              10 PD06Q1-ST-PROV-ABBR                PIC X(04).
              10 PD06Q1-PROD-BR-ABBR                PIC X(03).
              10 PD06Q1-LOB-TYP-CODE                PIC X(01).
              10 PD06Q1-PAS-CATGY-GRP-CODE          PIC X(03).
              10 PD06Q1-PMS-SRC-PROD-CODE           PIC X(07).
              10 PD06Q1-FILLER                      PIC X(100).
