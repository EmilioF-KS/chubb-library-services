      ******************************************************************
      * COPYBOOK EICP37Q1
      * SIZE -   634
      *
      * CREATED:        10/18/16
      * SERVICE:        CRP37X2 ICC Policy Contract Association
      * OPERATION:      AssociateContractNumber37X2
      ******************************************************************
       01 CP37Q1-MSG-REQUEST.
        02 CP37Q1-ASSOC-CNTRCT-NO-RQST.
           05 CP37Q1-HEADER.
              10 CP37Q1-OPERATION-NAME              PIC X(48).
              10 CP37Q1-USER-ID                     PIC X(08).
              10 CP37Q1-SRC-SYS-CODE                PIC X(02).
              10 CP37Q1-FILLER1                     PIC X(150).
           05 CP37Q1-REQUEST-DATA.
              10 CP37Q1-POL-PREFIX-CODE             PIC X(03).
              10 CP37Q1-ISO-CNTRY-CODE              PIC X(03).
              10 CP37Q1-SRC-SYS-POL-NO              PIC X(25).
              10 CP37Q1-ENTRY-TYP-CODE              PIC X(03).
              10 CP37Q1-SRC-SYS-TRANS-TYP-NAME      PIC X(40).
              10 CP37Q1-ASSOC-NEW-CNTRCT-NO-IND     PIC X(01).
              10 CP37Q1-CNTRCT-PRFX-C               PIC X(01).
              10 CP37Q1-ADDL-OPTIONS-TXT OCCURS 10 TIMES
                   INDEXED BY X-CP37Q1-ADDL-OPTIONS-TXT.
                 15 CP37Q1-ADDL-OPTION-TXT          PIC X(25).
              10 CP37Q1-FILLER                      PIC X(100).
