export interface Candidate {
  candidateId: string;
  name: string;
  email: string;
  primarySkill: string;
  secondarySkill?: string;
  tertiarySkill?: string;
  experience: number;
  isInternal: string;
  status: string;
  resumeLink?: string;
  jobRequestId: string;
  jobTitle: string;
}