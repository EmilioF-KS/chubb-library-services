      ******************************************************************
      * COPYBOOK EICP01Q2
      * SIZE - 356
      *
      * CREATED:        10/28/08
      * SERVICE:        CRP1X2 ICC RESOURCE RETRIEVAL
      * OPERATION:      GetAssignedResourceForPolicy
      * DATE FORMAT:    CCYY-MM-DD
      ******************************************************************
       01 CP01Q2-MSG-REQUEST.
        02 CP01Q2-GET-ASGN-RSRC-RQST.
           05 CP01Q2-HEADER.
              10 CP01Q2-OPERATION-NAME            PIC X(48).
              10 CP01Q2-USER-ID                   PIC X(08).
              10 CP01Q2-SRC-SYS-CODE              PIC X(02).
              10 CP01Q2-FILLER1                   PIC X(150).
           05 CP01Q2-REQUEST-DATA.
              10 CP01Q2-CNTL-NO                   PIC X(10).
              10 CP01Q2-OFFRG-NO                  PIC X(12).
              10 CP01Q2-POL-NO                    PIC X(12).
              10 CP01Q2-POL-TYP-CODE              PIC X(02).
              10 CP01Q2-POL-TYP-SUB-CODE          PIC X(02).
              10 CP01Q2-AS-OF-DATE                PIC X(10).
              10 CP01Q2-FILLER2                   PIC X(100).
